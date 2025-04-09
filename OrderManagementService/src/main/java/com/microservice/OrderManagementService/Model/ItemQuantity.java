package com.microservice.OrderManagementService.Model;

import lombok.*;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table
public class ItemQuantity {
    @Id
    private int itemid;
    private int itemprice;
    private String itemname;
    private int itemQuantity;


}
