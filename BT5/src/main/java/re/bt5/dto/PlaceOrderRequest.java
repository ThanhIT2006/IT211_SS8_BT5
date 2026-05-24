package re.bt5.dto;

import re.bt5.entity.StockOrder;
import re.bt5.validation.LotSize;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PlaceOrderRequest {
    @NotBlank(message = "Mã chứng khoán không được để trống")
    @Pattern(regexp = "[A-Z]{3}", message = "Mã chứng khoán phải viết hoa toàn bộ và có đúng 3 ký tự")
    private String stockCode;

    @NotNull(message = "Khối lượng đặt lệnh không được để trống")
    @Min(value = 100, message = "Khối lượng đặt lệnh tối thiểu là 100")
    @LotSize
    private Integer quantity;

    @NotNull(message = "Giá đặt lệnh không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Giá đặt lệnh phải lớn hơn 0")
    private Double price;

    @NotBlank(message = "Loại lệnh không được để trống")
    @Pattern(regexp = "BUY|SELL", message = "Loại lệnh chỉ được là BUY hoặc SELL")
    private String orderType;

    public StockOrder toEntity() {
        return new StockOrder(stockCode, quantity, price, orderType);
    }

    public String getStockCode() {
        return stockCode;
    }

    public void setStockCode(String stockCode) {
        this.stockCode = stockCode;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }
}