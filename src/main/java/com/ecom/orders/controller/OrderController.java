package com.ecom.orders.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.orders.model.APIResponse;
import com.ecom.orders.model.OrderRequest;
import com.ecom.orders.model.OrderResponse;
import com.ecom.orders.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Order API", description = "Manage orders")
public class OrderController {

	private final OrderService service;

	@PostMapping("/create")
	@Operation(summary = "Create a new order")
	public ResponseEntity<APIResponse<OrderResponse>> create(@Valid @RequestBody OrderRequest req,
			@RequestHeader(value = "X-Request-ID", required = false) String requestId) {
		OrderResponse resp = service.createOrder(req);
		return ResponseEntity.ok()
				.header("X-Request-ID", requestId != null ? requestId : "generated-" + System.currentTimeMillis())
				.body(APIResponse.success(resp, "Order placed successfully", "v1"));
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get order by ID")
	public ResponseEntity<APIResponse<OrderResponse>> getById(@PathVariable Long id,
			@RequestHeader(value = "X-Request-ID", required = false) String requestId) {
		OrderResponse resp = service.getOrder(id);
		return ResponseEntity.ok()
				.header("X-Request-ID", requestId != null ? requestId : "generated-" + System.currentTimeMillis())
				.body(APIResponse.success(resp, "Order retrieved successfully", "v1"));
	}
}
