package re.bt5.controller;

import re.bt5.dto.PlaceOrderRequest;
import re.bt5.dto.StockOrderResponse;
import re.bt5.entity.StockOrder;
import re.bt5.service.PlaceOrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final PlaceOrderService placeOrderService;

    public OrderController(PlaceOrderService placeOrderService) {
        this.placeOrderService = placeOrderService;
    }

    @PostMapping("/place")
    public ResponseEntity<StockOrderResponse> placeOrder(
            @RequestHeader("X-User") @NotBlank(message = "Header X-User không được để trống") String username,
            @Valid @RequestBody PlaceOrderRequest request
    ) {
        StockOrder savedOrder = placeOrderService.placeOrder(username.trim(), request.toEntity());
        return ResponseEntity.ok(StockOrderResponse.from(savedOrder));
    }
}