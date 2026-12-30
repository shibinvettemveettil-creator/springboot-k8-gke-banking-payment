package com.svv.bank_pyment_service.controller;

import com.svv.bank_pyment_service.service.OrderServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private OrderServiceClient orderServiceClient;

    @GetMapping("/name")
    public String getName()
    {
        return "This is payment service";
    }

    @GetMapping("/test")
    public String getOrderServiceTest()
    {
        return orderServiceClient.getTest().toString();
    }
}

