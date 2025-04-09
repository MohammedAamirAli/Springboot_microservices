package com.microservice.RestaurantSearchService;

import com.microservice.RestaurantSearchService.Model.ItemQuantity;
import com.microservice.RestaurantSearchService.Model.Restaurant;
import com.microservice.RestaurantSearchService.Model.RestaurantMenu;
import com.microservice.RestaurantSearchService.Repository.RestaurantRepository;
import com.microservice.RestaurantSearchService.Service.RestaurantServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ServiceTest {

    @Mock
    RestaurantRepository restaurantRepository;
    @InjectMocks
    RestaurantServiceImpl restaurantService;


    @Test
    public void test_restbyname(){
        List<Restaurant> restaurants= new ArrayList<Restaurant>();
        List<RestaurantMenu> menu =new ArrayList<RestaurantMenu>();
         menu.add(new RestaurantMenu(1,"rice",100));
         String restname="mehfil";
        restaurants.add(new Restaurant(1,"mehfil","hyderabad","10km","Indian","1000",menu));
        restaurants.add(new Restaurant(2,"bawarchi","secunderabad","15km","Chinese","1500",menu));


        restaurantService.restbyname(restname);
        verify(restaurantRepository,times(1)).getByRestaurantName(restname);


    }
    @Test
    public void test_restbylocation(){
        List<Restaurant> restaurants= new ArrayList<Restaurant>();
        List<RestaurantMenu> menu =new ArrayList<RestaurantMenu>();
        menu.add(new RestaurantMenu(1,"rice",100));
        String restloc="hyderabad";
        restaurants.add(new Restaurant(1,"mehfil","hyderabad","10km","Indian","1000",menu));
        restaurants.add(new Restaurant(2,"bawarchi","secunderabad","15km","Chinese","1500",menu));
        when(restaurantRepository.getByLocation(restloc)).thenReturn(restaurants);

        assertEquals(restloc,restaurantService.restbylocation(restloc).get(0).getLocation());


    }
    @Test
    public void test_restbycuisine(){
        List<Restaurant> restaurants= new ArrayList<Restaurant>();
        List<RestaurantMenu> menu =new ArrayList<RestaurantMenu>();
        menu.add(new RestaurantMenu(1,"rice",100));
        String restcuisine="Chinese";
        restaurants.add(new Restaurant(1,"mehfil","hyderabad","10km","Indian","1000",menu));
        restaurants.add(new Restaurant(2,"bawarchi","secunderabad","15km","Chinese","1500",menu));
        when(restaurantRepository.getByLocation(restcuisine)).thenReturn(restaurants);

        assertEquals(restcuisine,restaurantService.restbylocation(restcuisine).get(1).getCuisine());


    }

}
