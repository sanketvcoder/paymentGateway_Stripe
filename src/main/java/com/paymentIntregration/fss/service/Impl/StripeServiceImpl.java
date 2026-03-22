package com.paymentIntregration.fss.service.Impl;

import com.paymentIntregration.fss.dto.ProductRequest;
import com.paymentIntregration.fss.dto.StripeResponse;
import com.paymentIntregration.fss.service.StripeService;
import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StripeServiceImpl implements StripeService {

    @Value("${stripe.secretKey}")
    private String secretKey;
    @Override
    public StripeResponse checkoutProducts(ProductRequest productRequest) {

        Stripe.apiKey = secretKey;

        try {
            // Product Data
            SessionCreateParams.LineItem.PriceData.ProductData productData =
                    SessionCreateParams.LineItem.PriceData.ProductData.builder()
                            .setName(productRequest.getName())
                            .build();

            // Price Data
            SessionCreateParams.LineItem.PriceData priceData =
                    SessionCreateParams.LineItem.PriceData.builder()
                            .setCurrency(productRequest.getCurrency() == null ? "USD": productRequest.getCurrency())
                            .setUnitAmount(productRequest.getAmount() * 100) // paise
                            .setProductData(productData)
                            .build();

            // Line Item
            SessionCreateParams.LineItem lineItem =
                    SessionCreateParams.LineItem.builder()
                            .setQuantity(productRequest.getQuantity())
                            .setPriceData(priceData)
                            .build();

            // Session Params
            SessionCreateParams params =
                    SessionCreateParams.builder()
                            .setMode(SessionCreateParams.Mode.PAYMENT)
                            .setSuccessUrl("http://localhost:8080/success?session_id={CHECKOUT_SESSION_ID}")
                            .setCancelUrl("http://localhost:8080/cancel")
                            .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)

                            // 🔥 IMPORTANT
                            .putMetadata("productName", productRequest.getName())
                            .putMetadata("amount", String.valueOf(productRequest.getAmount()))

                            .addLineItem(lineItem)
                            .build();

            // Create Session
            Session session = Session.create(params);

            return StripeResponse.builder()
                    .status("SUCCESS")
                    .message("Payment session created")
                    .sessionId(session.getId())
                    .sessionUrl(session.getUrl())
                    .build();

        } catch (Exception e) {
            return StripeResponse.builder()
                    .status("FAILED")
                    .message(e.getMessage())
                    .build();
        }
    }
}