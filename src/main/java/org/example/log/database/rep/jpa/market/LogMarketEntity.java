package org.example.log.database.rep.jpa.market;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import org.example.database.auth.database.rep.jpa.user.UserEntity;
import org.example.database.common.rep.jpa.CommonDateEntity;

@Getter
@Setter
@Entity
@Table(name = "log_market_entity")
public class LogMarketEntity extends CommonDateEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    //BTC
    @Column(name = "coin_slct", nullable = false, length = 10, updatable = false)
    private String coinSlct;

    //l, s
    @Column(name = "margin_slct", nullable = false, length = 1, updatable = false)
    private String marginSlct;

    @Max(500)
    @Min(1)
    @Column(name = "margin", nullable = false, updatable = false)
    private Integer margin;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "cnt", nullable = false)
    private Double cnt;

    @Column(name = "clean_price", nullable = false)
    private Double cleanPrice;

    @Column(name = "user_id", nullable = false)
    private Long userId;
}