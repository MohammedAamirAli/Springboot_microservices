package com.microservice.OrderManagementService.Service;

import com.microservice.OrderManagementService.Model.OrderDetail;

public interface OrderService {
	 OrderDetail placeorderservice(OrderDetail order);
	OrderDetail vieworderservice(int orderid);
	void cancelorderservice(int orderid);
	String updateorderservice(OrderDetail order);
}
