package com.paymentIntregration.fss.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PayementController {
    @GetMapping("/success")
    public String success(@RequestParam(required = false) String session_id) {
        return "Payment Successful <br>Session ID: " + session_id;
    }

    @GetMapping("/cancel")
    public String cancel() {
        return " Payment Cancelled";
    }
}
