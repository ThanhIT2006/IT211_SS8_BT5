package re.bt5.aspect;

import re.bt5.entity.StockOrder;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {
    @Before("execution(* re.bt5.service.PlaceOrderService.placeOrder(..)) && args(username, order)")
    public void logRawOrder(String username, StockOrder order) {
        System.out.printf(
                "LoggingAspect - user=%s, stockCode=%s, quantity=%s, price=%s, orderType=%s%n",
                username,
                order.getStockCode(),
                order.getQuantity(),
                order.getPrice(),
                order.getOrderType()
        );
    }
}