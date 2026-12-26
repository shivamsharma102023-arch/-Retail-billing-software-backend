package com.Retail_Billing_Software.demo.Service.Service;

import com.Retail_Billing_Software.demo.Repository.OrderRepository;
import com.Retail_Billing_Software.demo.Request.OrderRequest;
import com.Retail_Billing_Software.demo.Request.PaymentVerificaitonRequest;
import com.Retail_Billing_Software.demo.Response.OrderResponse;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request);

     void deleteOrder(String orderId);

          List<OrderResponse> getLatestOrders();


    OrderResponse verifyPayment(PaymentVerificaitonRequest request);

  Double sumSalesByDate(LocalDate date);

  Long countByOrderDate(LocalDate date);

   List<OrderResponse>findRecentOrders();

}
