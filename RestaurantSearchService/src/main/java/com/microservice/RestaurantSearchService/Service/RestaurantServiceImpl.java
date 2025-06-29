package com.microservice.RestaurantSearchService.Service;

import com.microservice.RestaurantSearchService.Model.OrderDetail;
import com.microservice.RestaurantSearchService.Model.Restaurant;
import com.microservice.RestaurantSearchService.Repository.RestaurantRepository;
import com.microservice.RestaurantSearchService.interservice.ordeclient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
@Transactional
@Service
public class RestaurantServiceImpl implements RestaurantService{
    private RestaurantRepository restaurantRepository;
    private ordeclient ordeclient;

    @Autowired
    public RestaurantServiceImpl(RestaurantRepository restaurantRepository,ordeclient ordeclient) {
        this.restaurantRepository = restaurantRepository;
        this.ordeclient = ordeclient;
    }


    public OrderDetail getProductList(int orderId) throws NullPointerException {
        return ordeclient.getOrderById(orderId);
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

    @Transactional
    @Override
    public Restaurant addrestaurant(Restaurant restaurant) {
        Restaurant res = restaurantRepository.save(restaurant);
        return res;
    }
}
