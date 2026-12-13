package com.example.FeignClient_OrderService.service;

import com.example.FeignClient_OrderService.config.InventoryFeignClient;
import com.example.FeignClient_OrderService.entity.Inventory;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.jspecify.annotations.Nullable;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final InventoryFeignClient inventoryFeignClient;

    private final DiscoveryClient discoveryClient;

    public OrderService(InventoryFeignClient inventoryFeignClient, DiscoveryClient discoveryClient) {
        this.inventoryFeignClient = inventoryFeignClient;
        this.discoveryClient = discoveryClient;
    }


    public  String placeOrder(Long productId){

      List<ServiceInstance> list= discoveryClient.getInstances("feignclient-inventoryservice");

        //TODO call api using feign client
       Inventory inventory= this.inventoryFeignClient.checkInventory(productId);

       updateInventory(inventory);
        return  inventory != null && inventory.getQuantity() > 0? "ORDER PLACED":"ORDER NOT PLACED";
    }

    private void updateInventory(@Nullable Inventory inventory) {
        inventory.setQuantity(inventory.getQuantity()-1);
        //restClient.post().uri("http://localhost:8080/inventory/").body(inventory).retrieve().toBodilessEntity();
        this.inventoryFeignClient.updateInventory(inventory);
    }

}
