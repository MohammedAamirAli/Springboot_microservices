package com.microservice.OrderManagementService.Repository;

import com.microservice.OrderManagementService.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository  extends JpaRepository<OrderDetail,Integer> {
}
