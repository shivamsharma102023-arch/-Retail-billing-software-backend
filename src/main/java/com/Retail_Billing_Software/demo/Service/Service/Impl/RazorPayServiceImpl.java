package com.Retail_Billing_Software.demo.Service.Service.Impl;

import com.Retail_Billing_Software.demo.Response.OrderResponse;
import com.Retail_Billing_Software.demo.Response.RazorpayOrderResponse;
import com.Retail_Billing_Software.demo.Service.Service.RazorpayService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class RazorPayServiceImpl implements RazorpayService {

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    @Override
    public RazorpayOrderResponse createOrder(Double amount, String currency) throws RazorpayException {
        RazorpayClient razorpayClient = new RazorpayClient(razorpayKeyId , razorpayKeySecret);
        long amountInPaise = Math.round(amount * 100);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amountInPaise);
        orderRequest.put("currency", currency);
        orderRequest.put("receipt" , "order rcptid" + System.currentTimeMillis());
        orderRequest.put("payment_capture" , 1);
       Order order =  razorpayClient.orders.create(orderRequest);

       return convertToResponse(order);

                     }

    private RazorpayOrderResponse convertToResponse(Order order) {
     return RazorpayOrderResponse.builder()
                .id(order.get("id"))
                .entity(order.get("entity"))
                .amount(order.get("amount"))
                .currency(order.get("currency"))
                .status(order.get("status"))
                .created_At(order.get("created_at"))
                .receipt(order.get("receipt"))
                .build();
    }

}
