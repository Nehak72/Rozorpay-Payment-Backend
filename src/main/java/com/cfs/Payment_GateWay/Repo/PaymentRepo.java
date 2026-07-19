package com.cfs.Payment_GateWay.Repo;

import com.cfs.Payment_GateWay.entity.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepo extends JpaRepository<PaymentOrder,Long> {

    PaymentOrder findByOrderId(String orderId);


}
