package com.microservice.RestaurantSearchService.Repository;

import com.microservice.RestaurantSearchService.Model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant,Integer> {
    public List<Restaurant> getByLocation(@Param("Location") String Location);
    public List<Restaurant> getByCuisine(@Param("cuisine") String cuisine);
    public List<Restaurant> getBybudget(@Param("budget") String budget);
    public List<Restaurant> getBydistance(@Param("distance") String distance);
    public List<Restaurant> getByRestaurantName(@Param("RestaurantName") String RestaurantName);
}
