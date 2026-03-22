package com.paymentIntregration.fss.controller;

import com.paymentIntregration.fss.dto.ProductRequest;
import com.paymentIntregration.fss.dto.StripeResponse;
import com.paymentIntregration.fss.service.Impl.StripeServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product/v1")
@RequiredArgsConstructor
public class productCheckOutController {

    private final StripeServiceImpl stripeServiceimpl;

    @PostMapping("/checkout")
    public ResponseEntity<StripeResponse> checkoutProduct (@RequestBody ProductRequest productRequest){
        StripeResponse stripeResponse = stripeServiceimpl.checkoutProducts(productRequest);
        return ResponseEntity.status(HttpStatus.OK).body(stripeResponse);
    }




}
