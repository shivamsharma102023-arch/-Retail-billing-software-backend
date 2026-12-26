package com.Retail_Billing_Software.demo.Mapper;

import com.Retail_Billing_Software.demo.Domain.PaymentMethod;
import com.Retail_Billing_Software.demo.Entity.OrderEntity;
import com.Retail_Billing_Software.demo.Entity.OrderItemsEntity;
import com.Retail_Billing_Software.demo.Request.OrderRequest;
import com.Retail_Billing_Software.demo.Response.OrderResponse;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class OrderMapper {

    // OrderRequest -> OrderEntity
    public OrderEntity toOrderEntity(OrderRequest order) {

        System.out.println("========== ORDER DEBUG ==========");
        System.out.println("Order Request = " + order);
        System.out.println("Payment Method = " + order.getPaymentMethod());
        System.out.println("================================");


        return OrderEntity.builder()
                .customerName(order.getCustomerName())
                .phoneNumber(order.getPhoneNumber())
                .subtotal(order.getSubtotal())
                .tax(order.getTax())
                .grandTotal(order.getGrandTotal())
                .paymentMethod(
                        PaymentMethod.valueOf(order.getPaymentMethod())
                )
                .build();
    }


    // OrderItemRequest -> OrderItemsEntity
    public OrderItemsEntity toOrderItemsEntity(
            OrderRequest.OrderItemRequest req) {

        return OrderItemsEntity.builder()
                .itemId(req.getItemId())
                .name(req.getName())
                .price(req.getPrice())
                .quantity(req.getQuantity())
                .build();
    }


    // OrderEntity -> OrderResponse
    public OrderResponse toResponse(OrderEntity order) {

        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .customerName(order.getCustomerName())
                .phoneNumber(order.getPhoneNumber())
                .subtotal(order.getSubtotal())
                .tax(order.getTax())
                .grandTotal(order.getGrandTotal())
                .paymentMethod(order.getPaymentMethod())

                .items(
                        order.getItems()
                                .stream()
                                .map(this::toItemResponse)
                                .collect(Collectors.toList())
                )

                .paymentDetails(order.getPaymentDetails())
                .createdAt(order.getCreatedAt())
                .build();
    }


    // OrderItemsEntity -> OrderItemResponse
    private OrderResponse.OrderItemResponse toItemResponse(
            OrderItemsEntity item) {

        return OrderResponse.OrderItemResponse.builder()
                .itemId(item.getItemId())
                .name(item.getName())
                .price(item.getPrice())
                .quantity(item.getQuantity())
                .build();
    }
}