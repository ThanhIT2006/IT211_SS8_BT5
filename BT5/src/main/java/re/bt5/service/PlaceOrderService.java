package re.bt5.service;

import re.bt5.entity.StockOrder;
import re.bt5.exception.MarginViolationException;
import re.bt5.repository.AccountBalanceRepository;
import re.bt5.repository.StockOrderRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PlaceOrderService {
    private final StockOrderRepository stockOrderRepository;
    private static final double REFERENCE_PRICE = 100.0;
    private static final double MAX_ALLOWED_DEVIATION_RATE = 0.07;

    public PlaceOrderService(StockOrderRepository stockOrderRepository, AccountBalanceRepository accountBalanceRepository) {
        this.stockOrderRepository = stockOrderRepository;
    }

    @Transactional
    public StockOrder placeOrder(String username, StockOrder order) {
        validateBuyPriceMargin(order);
        return stockOrderRepository.save(order);
    }

    private void validateBuyPriceMargin(StockOrder order) {
        if (!"BUY".equals(order.getOrderType())) {
            return;
        }

        double deviationRate = Math.abs(order.getPrice() - REFERENCE_PRICE) / REFERENCE_PRICE;
        if (deviationRate > MAX_ALLOWED_DEVIATION_RATE) {
            throw new MarginViolationException(
                    String.format("Giá đặt mua %.2f vượt quá biên độ 7%% so với giá tham chiếu %.2f",
                            order.getPrice(), REFERENCE_PRICE)
            );
        }
    }
}