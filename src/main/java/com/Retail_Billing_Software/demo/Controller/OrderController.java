package com.Retail_Billing_Software.demo.Controller;

import com.Retail_Billing_Software.demo.Request.OrderRequest;
import com.Retail_Billing_Software.demo.Response.OrderResponse;
import com.Retail_Billing_Software.demo.Service.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> orderCreate(@RequestBody OrderRequest req){
        OrderResponse response = orderService.createOrder(req);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable String orderId){
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/latest")
    public ResponseEntity<List<OrderResponse>> readOrders(){
       List<OrderResponse> responses = orderService.getLatestOrders();
       return ResponseEntity.ok(responses);
    }

}
