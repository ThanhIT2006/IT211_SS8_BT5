package re.bt5.aspect;

import re.bt5.entity.StockOrder;
import re.bt5.exception.MarketClosedException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {
    private static final LocalTime MARKET_OPEN_TIME = LocalTime.of(9, 0);
    private static final LocalTime MARKET_CLOSE_TIME = LocalTime.of(22, 0);

    @Before("execution(* re.bt5.service.PlaceOrderService.placeOrder(..)) && args(username, order)")
    public void validateTradingTime(String username, StockOrder order) {
        LocalTime now = LocalTime.now();
        if (now.isBefore(MARKET_OPEN_TIME) || now.isAfter(MARKET_CLOSE_TIME)) {
            throw new MarketClosedException(
                    String.format("Sàn chứng khoán chỉ nhận lệnh từ 09:00 đến 15:00. Thời gian hiện tại: %s",
                            now.withNano(0))
            );
        }
    }
}