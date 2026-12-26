package com.Retail_Billing_Software.demo.Service.Service;

import com.Retail_Billing_Software.demo.Response.RazorpayOrderResponse;
import com.razorpay.RazorpayException;

public interface RazorpayService {

 RazorpayOrderResponse createOrder(Double amount , String currency) throws RazorpayException;
}
