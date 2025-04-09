package com.microservice.RestaurantSearchService.Model;


import lombok.*;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@NoArgsConstructor
@Data
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table
public class RestaurantMenu {

    @Id
    private int Columnid;
    private String Item;
    private int price;
}
