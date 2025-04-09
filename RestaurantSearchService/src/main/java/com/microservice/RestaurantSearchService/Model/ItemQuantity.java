package com.microservice.RestaurantSearchService.Model;

import lombok.*;

import javax.persistence.Id;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class ItemQuantity {
    @Id
    private int itemid;
    private int itemprice;
    private String itemname;
    private int itemQuantity;


}
