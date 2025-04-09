package com.microservice.OrderManagementService;

import com.microservice.OrderManagementService.Model.ItemQuantity;
import com.microservice.OrderManagementService.Model.OrderDetail;
import com.microservice.OrderManagementService.Repository.OrderRepository;
import com.microservice.OrderManagementService.Service.OrderServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ServiceTest {
    @Mock
    OrderRepository orderRepository;
    @InjectMocks
    OrderServiceImpl orderService;

    @Test
    public void test_orderview(){

        List<ItemQuantity> itemQuantityList = new ArrayList<ItemQuantity>();
        itemQuantityList.add(new ItemQuantity(1,120,"noodles",2));

        OrderDetail orderDetails= new OrderDetail(1,"1002",240,12,3,"112",itemQuantityList);

        when(orderService.vieworderservice(1)).thenReturn(orderDetails);

        assertEquals(orderDetails,orderService.vieworderservice(1));

    }

    @Test
  public void test_cancelorder(){
      List<ItemQuantity> itemQuantityList = new ArrayList<ItemQuantity>();
      itemQuantityList.add(new ItemQuantity(1,120,"noodles",2));
        orderService.cancelorderservice(1);
        verify(orderRepository,times(1)).deleteById(1);

  }
    @Test
    public void test_updateorder(){
        List<ItemQuantity> itemQuantityList = new ArrayList<ItemQuantity>();
        itemQuantityList.add(new ItemQuantity(1,120,"noodles",2));

        OrderDetail orderDetails= new OrderDetail(1,"1002",240,12,3,"112",itemQuantityList);

        orderService.updateorderservice(orderDetails);
        verify(orderRepository,times(1)).save(orderDetails);
    }



}
