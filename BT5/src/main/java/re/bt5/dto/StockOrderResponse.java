package re.bt5.dto;

import re.bt5.entity.StockOrder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StockOrderResponse {
    private Long id;
    private String stockCode;
    private Integer quantity;
    private Double price;
    private String orderType;
    private String message;

    public static StockOrderResponse from(StockOrder order) {
        StockOrderResponse response = new StockOrderResponse();
        response.setId(order.getId());
        response.setStockCode(order.getStockCode());
        response.setQuantity(order.getQuantity());
        response.setPrice(order.getPrice());
        response.setOrderType(order.getOrderType());
        response.setMessage("Đặt lệnh thành công");
        return response;
    }
}