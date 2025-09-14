package com.payment.stripe_integration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payment.stripe_integration.dto.ProductRequest;
import com.payment.stripe_integration.dto.StripeResponse;
import com.payment.stripe_integration.service.StripeService;

@RestController
@RequestMapping("/product")
public class ProductCheckoutController {

	@Autowired
	StripeService service;
	
	@PostMapping("/checkout")
	public ResponseEntity<StripeResponse> checkoutProduct(@RequestBody  ProductRequest product){
		StripeResponse resp = service.checkoutResponse(product);
		return ResponseEntity.status(HttpStatus.OK).body(resp);
	}
	
}
