package com.example.FeignClient_OrderService.config;

import com.example.FeignClient_OrderService.client.InventoryFeignClientConfig;
import com.example.FeignClient_OrderService.entity.Inventory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "feignclient-inventoryservice",
        configuration = InventoryFeignClientConfig.class )
public interface InventoryFeignClient {

    @GetMapping(value = "/inventory/{productId}")
    Inventory checkInventory(@PathVariable Long productId);

    @PostMapping(value = "/inventory/")
    String updateInventory(@RequestBody Inventory inventory);
}
