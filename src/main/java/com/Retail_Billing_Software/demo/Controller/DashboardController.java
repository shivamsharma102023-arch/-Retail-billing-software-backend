package com.Retail_Billing_Software.demo.Controller;

import com.Retail_Billing_Software.demo.Response.DashboardResponse;
import com.Retail_Billing_Software.demo.Response.OrderResponse;
import com.Retail_Billing_Software.demo.Service.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/dashboard")
public class DashboardController{

    private final OrderService orderService;

    @GetMapping
    public DashboardResponse getDashboardDate(){
        LocalDate today = LocalDate.now();
        orderService.sumSalesByDate(today);
        Double todaySale = orderService.sumSalesByDate(today);
        Long todayOrderCount = orderService.countByOrderDate(today);
       List<OrderResponse> recentOrders = orderService.findRecentOrders();
       return new DashboardResponse(
               todaySale != null ? todaySale : 0.0,
               todayOrderCount != null ? todayOrderCount : 0,
               recentOrders
       );

    }

}
