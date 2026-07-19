 package com.cfs.Payment_GateWay.controller;

import com.cfs.Payment_GateWay.Dto.PaymentStatusDto;
import com.cfs.Payment_GateWay.entity.PaymentOrder;
import com.cfs.Payment_GateWay.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

 @RestController
@CrossOrigin
@RequestMapping("/api/payment")
public class PaymentController{
    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody PaymentOrder order)
    {
        System.out.println("Inside controller.........");
        try{
            String response = paymentService.createOrder(order);
            return ResponseEntity.ok(
                    new java.util.HashMap<String, Object>() {{
                        put("success", true);
                        put("order", response);
                    }}
            );

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", e.getMessage(),
                            "success", false
                    ));
        }


    }

     @PostMapping("/update-order")
     public ResponseEntity<String> updateOrder(@RequestBody PaymentStatusDto dto) {
         System.out.println("UPDATE ORDER CALLED 👉 " + dto.getPaymentId());

         paymentService.updateOrderStatus(
                 dto.getPaymentId(),
                 dto.getOrderId(),
                 dto.getStatus()
         );

         return ResponseEntity.ok("Order Updated Successfully");
     }



 }
