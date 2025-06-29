package com.microservice.RestaurantSearchService.interservice;

import com.microservice.RestaurantSearchService.Model.OrderDetail;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ORDERMANAGEMENTSERVICE")
public interface ordeclient {

    @GetMapping("/api/v1/order/vieworder/{orderId}")
    OrderDetail getOrderById(@PathVariable("orderId") int orderId);
}
