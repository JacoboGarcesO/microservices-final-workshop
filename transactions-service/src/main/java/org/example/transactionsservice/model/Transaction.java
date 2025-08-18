package org.example.transactionsservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@Table("transactions")
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    private Long id;
    @Column("account_id")
    private Long accountId;
    private String type;
    private BigDecimal amount;
    @Column("created_at")
    private LocalDateTime createdAt;

}
