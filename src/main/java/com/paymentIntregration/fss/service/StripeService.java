package com.paymentIntregration.fss.service;

import com.paymentIntregration.fss.dto.ProductRequest;
import com.paymentIntregration.fss.dto.StripeResponse;

public interface StripeService {
    StripeResponse checkoutProducts(ProductRequest productRequest);
}