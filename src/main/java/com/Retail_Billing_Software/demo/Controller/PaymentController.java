package com.Retail_Billing_Software.demo.Controller;


import com.Retail_Billing_Software.demo.Request.PaymentRequest;
import com.Retail_Billing_Software.demo.Request.PaymentVerificaitonRequest;
import com.Retail_Billing_Software.demo.Response.OrderResponse;
import com.Retail_Billing_Software.demo.Response.RazorpayOrderResponse;
import com.Retail_Billing_Software.demo.Service.Service.OrderService;
import com.Retail_Billing_Software.demo.Service.Service.RazorpayService;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final RazorpayService razorpayService;
    private final OrderService orderService;

    @PostMapping("/create-order")
    @ResponseStatus(HttpStatus.CREATED)
    public RazorpayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException {
         return razorpayService.createOrder(request.getAmount() , request.getCurrency());
    }

    @PostMapping("/verify")
    public OrderResponse verifyPayment(@RequestBody PaymentVerificaitonRequest request){
      return orderService.verifyPayment(request);
    }
}
