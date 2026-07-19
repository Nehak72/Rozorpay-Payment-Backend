package com.cfs.Payment_GateWay.service;

import com.cfs.Payment_GateWay.Repo.PaymentRepo;
import com.cfs.Payment_GateWay.entity.PaymentOrder;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    @Value("${rzp.key_id}")
    private String keyId;

    @Value("${rzp.key_secret}")
    private String keySecret;

    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private EmailService emailService;

    public String createOrder(PaymentOrder orderDetails) throws RazorpayException {

        RazorpayClient client = new RazorpayClient(keyId, keySecret);

        JSONObject orderRequest = new JSONObject();

        // Convert amount to paise (IMPORTANT)
        long amountInPaise = Math.round(orderDetails.getAmount() * 100);

        orderRequest.put("amount", amountInPaise);
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + UUID.randomUUID());

        Order razorpayOrder = client.orders.create(orderRequest);

        orderDetails.setOrderId(razorpayOrder.get("id"));
        orderDetails.setStatus("CREATED");
        orderDetails.setCreatedAt(LocalDateTime.now());

        paymentRepo.save(orderDetails);

        return razorpayOrder.toJson().toString();
    }

    public void updateOrderStatus(String paymentId, String orderId, String status) {

        System.out.println("paymentId = " + paymentId);
        System.out.println("orderId = " + orderId);
        System.out.println("status = " + status);

        PaymentOrder order = paymentRepo.findByOrderId(orderId);

        if (order == null) {
            System.out.println("❌ Order NOT FOUND in DB");
            throw new RuntimeException("Order not found: " + orderId);
        }

        order.setPaymentId(paymentId);
        order.setStatus(status);

        paymentRepo.save(order);

        if ("SUCCESS".equalsIgnoreCase(status) || "PAID".equalsIgnoreCase(status)) {
            emailService.sendEmail(
                    order.getEmail(),
                    order.getName(),
                    order.getCourseName(),
                    order.getAmount()
            );
        }
    }

}
