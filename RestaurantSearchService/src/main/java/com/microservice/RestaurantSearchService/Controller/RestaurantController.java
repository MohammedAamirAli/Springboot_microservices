package com.microservice.RestaurantSearchService.Controller;

import com.microservice.RestaurantSearchService.Model.OrderDetail;
import com.microservice.RestaurantSearchService.Model.Restaurant;
import com.microservice.RestaurantSearchService.Service.RestaurantService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/restaurant")
public class RestaurantController {
    Logger logger = LoggerFactory.getLogger(RestaurantController.class);
    @Autowired
    RestTemplate restTemplate;

//    @Autowired
//    Restaurant restaurant;

    RestaurantService restaurantService;
    @Autowired
    public RestaurantController(RestaurantService restaurantService){
        this.restaurantService=restaurantService;
    }

    @GetMapping("/hell")
    public String just(){
        return "this restaurant";
    }


    @PostMapping(value="/addrestaurant")
    public ResponseEntity<Map<String,String>> addrestaurant(@RequestBody Restaurant restaurant ){
            Restaurant res= restaurantService.addrestaurant(restaurant);
             Map<String,String> map = new HashMap<>();
             map.put("Restaurant name",res.getRestaurantName());
             map.put("restaurantid", String.valueOf(res.getRestaurantid()));

             return ResponseEntity.status(HttpStatus.CREATED).body(map);

    }


    @RequestMapping(value = "/vieworder/{orderid}")
    //@CircuitBreaker(name ="RestaurantSearchservice",fallbackMethod = "getapidown")
    public OrderDetail getProductList(@PathVariable int orderid) throws NullPointerException {
//        HttpHeaders headers = new HttpHeaders();
//        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
//        HttpEntity<OrderDetail> entity = new HttpEntity<OrderDetail>(headers);
//
//        return restTemplate.exchange("http://OrderManagementService/api/v1/order/vieworder/"+ orderid, HttpMethod.GET, entity, OrderDetail.class).getBody();
         return restaurantService.getProductList(orderid);

    }
    @RequestMapping(value = "/placeorder", method = RequestMethod.POST)
    public String createProducts(@RequestBody OrderDetail orderDetail) {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        HttpEntity<OrderDetail> entity = new HttpEntity<OrderDetail>(orderDetail,headers);
        System.out.println(orderDetail);
        logger.info("Order placed");
        return restTemplate.exchange(
                "http://OrderManagementService/api/v1/order/placeorder", HttpMethod.POST, entity, String.class).getBody();
    }
    @RequestMapping(value = "/cancelorder/{orderid}", method = RequestMethod.DELETE)
    public String  ordercancel(@PathVariable int orderid) {
        HttpHeaders headers = new HttpHeaders();
        HttpEntity<String> entity = new HttpEntity<String>("order cancelled",headers);
        logger.info("Order cancalled");
        return restTemplate.exchange(
                "http://OrderManagementService/api/v1/order/cancelorder/"+orderid, HttpMethod.DELETE, entity, String.class).getBody();
    }
    @RequestMapping(value = "/updateorder", method = RequestMethod.PUT)
    public String updateProduct( @RequestBody OrderDetail orderDetail) {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        HttpEntity<OrderDetail> entity = new HttpEntity<OrderDetail>(orderDetail,headers);

        return restTemplate.exchange(
                "http://OrderManagementService/api/v1/order/updateorder", HttpMethod.PUT, entity, String.class).getBody();
    }
    @RequestMapping  ("/RestaurantName/{RestName}")
    List<Restaurant> Restaurantname(@PathVariable("RestName") String RestName ){

        List<Restaurant> rest = restaurantService.restbyname(RestName);

        return rest;
    }
    @RequestMapping  ("/location/{location}")
    List<Restaurant> Restaurantloc(@PathVariable("location") String location ){
        String loc= location;
        List<Restaurant> rest = restaurantService.restbylocation(loc);

        return rest;
    }
    @RequestMapping  ("/distance/{dis}")
    List<Restaurant> Restaurantdistance(@PathVariable("dis") String dis ){

        List<Restaurant> rest = restaurantService.restbydistance(dis);

        return rest;
    }
    @RequestMapping  ("/cuisine/{cuisine}")
    List<Restaurant> Restaurantcuisine(@PathVariable("cuisine") String cuisine ){

        List<Restaurant> rest = restaurantService.restbycuisine(cuisine);

        return rest;
    }
    @RequestMapping  ("/budget/{budget}")
    List<Restaurant> Restaurantbudget(@PathVariable("budget") String budget ){

        List<Restaurant> rest = restaurantService.restbybudget(budget);

        return rest;
    }

    public String getapidown(Exception e){

        String status="Service is down";

        return status;
    }

}
