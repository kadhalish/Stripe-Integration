package com.payment.stripe_integration.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.payment.stripe_integration.dto.ProductRequest;
import com.payment.stripe_integration.dto.StripeResponse;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import com.stripe.param.checkout.SessionCreateParams.LineItem;
import com.stripe.param.checkout.SessionCreateParams.LineItem.PriceData;
import com.stripe.param.checkout.SessionCreateParams.LineItem.PriceData.ProductData;

@Service
public class StripeService {

	@Value("${secret.key}")
	private String stripeKey;

	public StripeResponse checkoutResponse(ProductRequest product) {
		Stripe.apiKey = stripeKey;
		
		if (product.getAmount() < 1) {
		    throw new IllegalArgumentException("Amount must be at least 1 paise (INR).");
		}
		if (product.getQuantity() < 1) {
		    throw new IllegalArgumentException("Quantity must be at least 1.");
		}
		System.out.println("The secret key is: "+stripeKey);
		ProductData productData = SessionCreateParams.LineItem.PriceData.ProductData.builder()
				.setName(product.getName()).build();
		PriceData priceData = SessionCreateParams.LineItem.PriceData.builder().setProductData(productData)
				.setCurrency(product.getCurrency()!=null?product.getCurrency():"USD").setUnitAmount(product.getAmount()).build();
		LineItem lineItem = SessionCreateParams.LineItem.builder().setPriceData(priceData)
				.setQuantity(product.getQuantity()).build();
		SessionCreateParams params = SessionCreateParams.builder().setMode(SessionCreateParams.Mode.PAYMENT)
				.setSuccessUrl("http://localhost:9001/success").setCancelUrl("http://localhost:9001/cancel")
				.addLineItem(lineItem).build();
		Session session = null;
		try {
			session = Session.create(params);
		} catch (StripeException e) {
			e.printStackTrace();
		}

		return StripeResponse.builder().status("SUCCESS").message("Payment session created").sessionId(session.getId())
				.url(session.getUrl()).build();
	}

}
