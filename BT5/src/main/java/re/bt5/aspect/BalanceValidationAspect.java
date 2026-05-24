package re.bt5.aspect;

import re.bt5.entity.AccountBalance;
import re.bt5.entity.StockOrder;
import re.bt5.exception.InsufficientFundsException;
import re.bt5.repository.AccountBalanceRepository;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class BalanceValidationAspect {
    private final AccountBalanceRepository accountBalanceRepository;
    public BalanceValidationAspect(AccountBalanceRepository accountBalanceRepository) {
        this.accountBalanceRepository = accountBalanceRepository;
    }

    @Before("execution(* re.bt5.service.PlaceOrderService.placeOrder(..)) && args(username, order)")
    public void validateCashBalance(String username, StockOrder order) {
        if (!"BUY".equals(order.getOrderType())) {
            return;
        }

        AccountBalance accountBalance = accountBalanceRepository.findById(username)
                .orElseThrow(() -> new InsufficientFundsException(
                        String.format("Không tìm thấy tài khoản giao dịch của nhà đầu tư %s", username)
                ));

        double requiredCash = order.getQuantity() * order.getPrice();
        if (accountBalance.getCashAvailable() < requiredCash) {
            throw new InsufficientFundsException(
                    String.format("Số dư khả dụng %.2f không đủ để đặt lệnh mua trị giá %.2f",
                            accountBalance.getCashAvailable(), requiredCash)
            );
        }
    }
}