package com.microservice.OrderManagementService.Controller;

import com.microservice.OrderManagementService.Model.OrderDetail;
import com.microservice.OrderManagementService.Service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    Logger logger = LoggerFactory.getLogger(OrderController.class);
    OrderService orderService;
    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    @GetMapping("/hello")
    public String tocheck(){
        return "hello world";
    }

    @RequestMapping("/order/vieworder/{orderid}")
    public OrderDetail vieworder(@PathVariable int orderid){

      OrderDetail orderview=orderService.vieworderservice(orderid);
        logger.info("Order view");
        return orderview;

    }
    @RequestMapping(value = "/order/placeorder" , method = RequestMethod.POST)
    public String  placeorder(@RequestBody OrderDetail orderDetail){
          logger.info("object", orderDetail.toString());
        System.out.println("Item Count: " + orderDetail.toString());
          OrderDetail order =orderService.placeorderservice(orderDetail);
        logger.info("Order is placed");
        return "order is placed,Total price:"+order.getTotalPrice()+",Paymentid:"+order.getPaymentId()+",orderid:"+order.getOrderid();

    }
    @RequestMapping(value = "/order/cancelorder/{orderid}" , method = RequestMethod.DELETE)
    public String  Cancelorder(@PathVariable int orderid){
        orderService.cancelorderservice(orderid);
        logger.error("Order Cancelled!");
        return "Order cancelled Successfully! with orderid"+orderid;
    }
    @RequestMapping(value = "/order/updateorder" , method = RequestMethod.PUT)
    public String  updateorder(@RequestBody OrderDetail orderDetail){

         String msg=orderService.updateorderservice(orderDetail);
        logger.info("Order updated");
        return msg;

    }

}

