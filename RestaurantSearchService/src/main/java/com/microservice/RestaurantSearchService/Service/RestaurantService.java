package com.microservice.RestaurantSearchService.Service;

import com.microservice.RestaurantSearchService.Model.OrderDetail;
import com.microservice.RestaurantSearchService.Model.Restaurant;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RestaurantService {
       List<Restaurant> restbyname(String name);
       List<Restaurant> restbylocation(String loc);
       List<Restaurant> restbydistance(String dis);
       List<Restaurant> restbycuisine(String cuisine);
       List<Restaurant> restbybudget(String budget);
       Restaurant addrestaurant(Restaurant restaurant);
       OrderDetail getProductList(int orderId);



}
