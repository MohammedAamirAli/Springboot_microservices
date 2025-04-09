package com.microservice.RestaurantSearchService.Service;

import com.microservice.RestaurantSearchService.Model.Restaurant;
import com.microservice.RestaurantSearchService.Repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
@Transactional
@Service
public class RestaurantServiceImpl implements RestaurantService{
    private RestaurantRepository restaurantRepository;
    @Autowired
    public RestaurantServiceImpl(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Transactional
    @Override
    public List<Restaurant> restbyname(String restaurantname) {
        List<Restaurant> restaurant=restaurantRepository.getByRestaurantName(restaurantname);
        return restaurant;
    }
    @Transactional
    @Override
    public List<Restaurant> restbylocation(String loc) {
        List<Restaurant> restaurant=restaurantRepository.getByLocation(loc);
        return restaurant;
    }
    @Transactional
    @Override
    public List<Restaurant> restbydistance(String dis) {
        List<Restaurant> restaurant=restaurantRepository.getBydistance(dis);
        return restaurant;
    }
    @Transactional
    @Override
    public List<Restaurant> restbycuisine(String cuisine) {
        List<Restaurant> restaurant=restaurantRepository.getByCuisine(cuisine);
        return restaurant;
    }
    @Transactional
    @Override
    public List<Restaurant> restbybudget(String budget) {
        List<Restaurant> restaurant=restaurantRepository.getBybudget(budget);
        return restaurant;
    }
}
