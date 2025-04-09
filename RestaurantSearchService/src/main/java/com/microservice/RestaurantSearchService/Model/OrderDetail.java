package com.microservice.RestaurantSearchService.Model;

import lombok.*;

import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.List;

//@JsonInclude(JsonInclude.Include.NON_DEFAULT)

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class OrderDetail {

    @Id
    private int orderid;
    private String restaurantId;
    private int totalPrice;
    private long orderTime;
    private long deliveryTime;
    private String paymentId;
    @OneToMany
    private List<ItemQuantity> items;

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