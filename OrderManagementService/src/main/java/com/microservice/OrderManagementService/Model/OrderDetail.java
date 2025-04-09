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