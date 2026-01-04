package com.microservice.OrderManagementService.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import javax.persistence.*;
import java.util.List;


@JsonIgnoreProperties(value= {"handler","hibernateLazyInitializer","FieldHandler"})
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table
public class OrderDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderid;
    private String restaurantId;
    private int totalPrice;
    private long orderTime;
    private long deliveryTime;
    private String paymentId;
    @OneToMany(cascade =CascadeType.ALL)
    @JoinColumn(name ="fk_id",referencedColumnName="orderId")
    private List<ItemQuantity> items;
    
    


    public OrderDetail(int orderid, String restaurantId, int totalPrice, long orderTime, long deliveryTime,
			String paymentId, List<ItemQuantity> items) {
		super();
		this.orderid = orderid;
		this.restaurantId = restaurantId;
		this.totalPrice = totalPrice;
		this.orderTime = orderTime;
		this.deliveryTime = deliveryTime;
		this.paymentId = paymentId;
		this.items = items;
	}




	public int getOrderid() {
		return orderid;
	}




	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}




	public String getRestaurantId() {
		return restaurantId;
	}




	public void setRestaurantId(String restaurantId) {
		this.restaurantId = restaurantId;
	}




	public int getTotalPrice() {
		return totalPrice;
	}




	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}




	public long getOrderTime() {
		return orderTime;
	}




	public void setOrderTime(long orderTime) {
		this.orderTime = orderTime;
	}




	public long getDeliveryTime() {
		return deliveryTime;
	}




	public void setDeliveryTime(long deliveryTime) {
		this.deliveryTime = deliveryTime;
	}




	public String getPaymentId() {
		return paymentId;
	}




	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}




	public List<ItemQuantity> getItems() {
		return items;
	}




	public void setItems(List<ItemQuantity> items) {
		this.items = items;
	}




	@Override
    public String toString() {
        return "OrderDetail{" +
                "orderid=" + orderid +
                ", restaurantId='" + restaurantId + '\'' +
                ", totalPrice=" + totalPrice +
                ", orderTime=" + orderTime +
                ", deliveryTime=" + deliveryTime +
                ", paymentId='" + paymentId + '\'' +
                ", items=" + items +
                '}';
    }


}