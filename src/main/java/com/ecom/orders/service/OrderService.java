package com.ecom.orders.service;

import java.math.BigDecimal;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ecom.orders.entity.Order;
import com.ecom.orders.exception.BusinessException;
import com.ecom.orders.model.APIResponse;
import com.ecom.orders.model.OrderRequest;
import com.ecom.orders.model.OrderResponse;
import com.ecom.orders.model.ProductResponse;
import com.ecom.orders.repository.OrderRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

	private final OrderRepository orderRepo;
	private final RestTemplate restTemplate;

	private final String PRODUCT_SERVICE_URL = "http://localhost:8081/products/";

	@Transactional(rollbackOn = Exception.class)
	public OrderResponse createOrder(OrderRequest req) {
		log.info("Creating order for user {} for product {} qty {}", req.userId(), req.productId(), req.quantity());

		try {

			// 🔹 External call
			log.debug("Calling Product Service for productId={}", req.productId());

			ResponseEntity<APIResponse<ProductResponse>> response = restTemplate.exchange(
					PRODUCT_SERVICE_URL + req.productId(), HttpMethod.GET, null, new ParameterizedTypeReference<>() {
					});

			log.debug("Received response from Product Service: status={}", response.getStatusCode());

			APIResponse<ProductResponse> apiResponse = response.getBody();

			// 🔹 Validation checks
			if (apiResponse == null) {
				log.error("Product API response is null for productId={}", req.productId());
				throw new BusinessException("PRODUCT_NOT_FOUND", "Product not found");
			}

			if (!apiResponse.success()) {
				log.warn("Product API returned failure for productId={}, message={}", req.productId(),
						apiResponse.message());
				throw new BusinessException("PRODUCT_NOT_FOUND", "Product not found");
			}

			ProductResponse product = apiResponse.data();

			if (product == null || product.stock() == null) {
				log.error("Invalid product data received for productId={}", req.productId());
				throw new BusinessException("PRODUCT_DATA_ERROR", "Invalid product data");
			}

			if (product.stock() < req.quantity()) {
				log.warn("Insufficient stock for productId={}, available={}, requested={}", req.productId(),
						product.stock(), req.quantity());
				throw new BusinessException("INSUFFICIENT_STOCK", "Not enough stock available");
			}

			// 🔹 Business logic
			Order order = new Order();
			order.setUserId(req.userId());
			order.setProductId(req.productId());
			order.setQuantity(req.quantity());
			order.setTotalPrice(product.price().multiply(BigDecimal.valueOf(req.quantity())));
			order.setStatus("PLACED");

			log.debug("Saving order for userId={}, productId={}", req.userId(), req.productId());

			orderRepo.save(order);

			// 🔹 Success log (VERY IMPORTANT)
			log.info("Order created successfully: orderId={}, userId={}, productId={}, totalPrice={}", order.getId(),
					order.getUserId(), order.getProductId(), order.getTotalPrice());

			return new OrderResponse(order.getId(), order.getUserId(), order.getProductId(), order.getQuantity(),
					order.getTotalPrice(), order.getStatus());

		} catch (BusinessException ex) {
			// 🔹 Business errors (already meaningful)
			log.warn("Business exception while creating order for userId={}, reason={}", req.userId(), ex.getMessage());
			throw ex;

		} catch (Exception ex) {
			// 🔹 System failures
			log.error("Unexpected error while creating order for userId={}", req.userId(), ex);
			throw ex;
		}
	}

	public OrderResponse getOrder(Long id) {
		log.info("Fetching order for orderId={}", id);

		try {

			log.debug("Calling DB to fetch order for orderId={}", id);

			Order order = orderRepo.findById(id).orElseThrow(() -> {
				log.warn("Order not found for orderId={}", id);
				return new BusinessException("ORDER_NOT_FOUND", "Order not found");
			});

			log.info("Order fetched successfully: orderId={}, userId={}, status={}", order.getId(), order.getUserId(),
					order.getStatus());

			return new OrderResponse(order.getId(), order.getUserId(), order.getProductId(), order.getQuantity(),
					order.getTotalPrice(), order.getStatus());

		} catch (BusinessException ex) {
			// already meaningful (not found case)
			throw ex;

		} catch (Exception ex) {
			log.error("Unexpected error while fetching order for orderId={}", id, ex);
			throw ex;
		}
	}
}
