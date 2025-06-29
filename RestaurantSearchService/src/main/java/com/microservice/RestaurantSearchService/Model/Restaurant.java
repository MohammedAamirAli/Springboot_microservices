package com.microservice.RestaurantSearchService.Model;

import lombok.*;

import javax.persistence.*;
import java.util.List;
@NoArgsConstructor
@Data
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table
@NamedQueries({
        @NamedQuery(name = "Restaurant.getByLocation", query = "SELECT u FROM Restaurant u WHERE u.Location =?1"),
        @NamedQuery(name = "Restaurant.getByCuisine", query = "SELECT u FROM Restaurant u WHERE u.cuisine =?1"),
        @NamedQuery(name = "Restaurant.getByRestaurantName", query = "SELECT u FROM Restaurant u WHERE u.RestaurantName =?1"),
        @NamedQuery(name = "Restaurant.getBydistance", query = "SELECT u FROM Restaurant u WHERE u.distance =?1"),
        @NamedQuery(name = "Restaurant.getBybudget", query = "SELECT u FROM Restaurant u WHERE u.budget =?1")
})
public class Restaurant {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int Restaurantid;
   private String RestaurantName;
   private String Location;
   private String distance;
   private String cuisine;
   private String budget;
   @OneToMany(cascade = CascadeType.ALL)
   @JoinColumn(name ="fk_id",referencedColumnName="Restaurantid")
   private List<RestaurantMenu> menu;




}
