package com.microservice.RestaurantSearchService.Model;


import lombok.*;

import javax.persistence.*;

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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Columnid;

    private String Item;
    private int price;
}
