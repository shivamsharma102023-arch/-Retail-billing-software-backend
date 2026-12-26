package com.Retail_Billing_Software.demo.Service.Service.Impl;

import com.Retail_Billing_Software.demo.Domain.PaymentMethod;
import com.Retail_Billing_Software.demo.Entity.OrderEntity;
import com.Retail_Billing_Software.demo.Entity.OrderItemsEntity;
import com.Retail_Billing_Software.demo.Mapper.OrderMapper;
import com.Retail_Billing_Software.demo.Repository.OrderRepository;
import com.Retail_Billing_Software.demo.Request.OrderRequest;
import com.Retail_Billing_Software.demo.Request.PaymentVerificaitonRequest;
import com.Retail_Billing_Software.demo.Response.OrderResponse;
import com.Retail_Billing_Software.demo.Response.PaymentDetails;
import com.Retail_Billing_Software.demo.Service.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;


    @Override
    public OrderResponse createOrder(OrderRequest request) {

        // Request → Entity
        OrderEntity order = orderMapper.toOrderEntity(request);


        // Payment logic
        PaymentDetails paymentDetails = new PaymentDetails();

        paymentDetails.setStatus(
                order.getPaymentMethod() == PaymentMethod.CASH
                        ? PaymentDetails.PaymentStatus.COMPLETED
                        : PaymentDetails.PaymentStatus.PENDING
        );

        order.setPaymentDetails(paymentDetails);


        // Cart items → Order items
        List<OrderItemsEntity> orderItems = request.getCartItems()
                .stream()
                .map(orderMapper::toOrderItemsEntity)
                .collect(Collectors.toList());

        order.setItems(orderItems);


        // Save
        order = orderRepository.save(order);


        // Entity → Response
        return orderMapper.toResponse(order);
    }


    @Override
    public void deleteOrder(String orderId) {
    OrderEntity existingOrder = orderRepository.findByOrderId(orderId)
            .orElseThrow(()-> new RuntimeException("Order not found"));
       orderRepository.delete(existingOrder);
    }


    @Override
    public List<OrderResponse> getLatestOrders() {
      return orderRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse verifyPayment(PaymentVerificaitonRequest request) {
      OrderEntity existingOrder =  orderRepository.findByOrderId(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

      if(!verifyRazorpaySignature(request.getRazorpayOrderId(),
              request.getRazorpayPaymentId(),
              request.getRazorpaySignature())) {
          throw new RuntimeException("Payment verification failed");
      }
      PaymentDetails paymentDetails = existingOrder.getPaymentDetails();
       paymentDetails.setRazorpayOrderId(request.getRazorpayOrderId());
       paymentDetails.setRazorpayPaymentId(request.getRazorpayPaymentId());
       paymentDetails.setRazorpaySignature(request.getRazorpaySignature());
       paymentDetails.setStatus(PaymentDetails.PaymentStatus.COMPLETED);

       existingOrder = orderRepository.save(existingOrder);
       return orderMapper.toResponse(existingOrder);
    }

    @Override
    public Double sumSalesByDate(LocalDate date) {
      return  orderRepository.sumSalesByDate(date);
    }

    @Override
    public Long countByOrderDate(LocalDate date) {
        return orderRepository.countByOrderDate(date);
    }

    @Override
    public List<OrderResponse> findRecentOrders() {
        return orderRepository.findRecentOrders(PageRequest.of(0,5))
                .stream()
                .map(orderMapper ::toResponse)
                .collect(Collectors.toList());
    }

    private boolean verifyRazorpaySignature(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        return  true;
    }
}