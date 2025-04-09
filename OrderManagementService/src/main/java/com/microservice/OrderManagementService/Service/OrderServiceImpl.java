package com.microservice.OrderManagementService.Service;

import com.microservice.OrderManagementService.Model.ItemQuantity;
import com.microservice.OrderManagementService.Model.OrderDetail;
import com.microservice.OrderManagementService.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class OrderServiceImpl implements OrderService{
	 private OrderRepository orderRepository;

	    @Autowired
	    public OrderServiceImpl(OrderRepository orderRepository) {
	        this.orderRepository = orderRepository;
	    }

	    @Override
	    public OrderDetail placeorderservice(OrderDetail orderDetail) {
	        //order.setOrderTime(System.currentTimeMillis());
	        //order.setTotalPrice(order.getItems().stream().mapToInt(e -> e.getPrice() * e.getQuantity()).sum());
			List<ItemQuantity> items = new ArrayList<ItemQuantity>();
			items = orderDetail.getItems();
			int total=0;
			int itemp=0;
			for(int i=0;i< items.size();i++){
				itemp= (items.get(i).getItemprice())*(items.get(i).getItemQuantity());
				total=total+itemp;
			}
			//System.out.println(total);
			orderDetail.setTotalPrice(total);
			//System.out.println(orderDetail);
	        return orderRepository.save(orderDetail);
	    }

	@Override
	public OrderDetail vieworderservice(int orderid) {
		OrderDetail  orderview=orderRepository.getById(orderid);
		return orderview;
	}

	@Override
	public void cancelorderservice(int orderid) {
		orderRepository.deleteById(orderid);
	}

	@Override
	public String updateorderservice(OrderDetail orderDetail) {
		List<ItemQuantity> items = new ArrayList<ItemQuantity>();
		items = orderDetail.getItems();
		int total=0;
		int itemp=0;
		for(int i=0;i< items.size();i++){
			itemp= (items.get(i).getItemprice())*(items.get(i).getItemQuantity());
			total=total+itemp;
		}
		//System.out.println(total);
		orderDetail.setTotalPrice(total);
		orderRepository.save(orderDetail);
			return "updated order successfully! total price is:"+total;
	}

}
