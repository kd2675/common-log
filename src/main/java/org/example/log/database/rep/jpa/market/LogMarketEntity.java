package org.example.log.database.rep.jpa.market;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;
import org.example.database.auth.database.rep.jpa.user.UserEntity;
import org.example.database.common.rep.jpa.CommonDateEntity;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "log_market_entity")
public class LogMarketEntity extends CommonDateEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "log_given", nullable = false, columnDefinition = "TEXT", updatable = false)
    private String logGiven;

    @Column(name = "log_when", nullable = false, columnDefinition = "TEXT", updatable = false)
    private String logWhen;

    @Column(name = "log_then", nullable = false, columnDefinition = "TEXT", updatable = false)
    private String logThen;
}