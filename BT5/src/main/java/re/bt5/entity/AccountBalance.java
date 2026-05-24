package re.bt5.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "stock_order")
@Data
public class AccountBalance {
    @Id
    @Column(nullable = false, length = 100)
    private String username;

    @Column(name = "cash_available", nullable = false)
    private Double cashAvailable;
}