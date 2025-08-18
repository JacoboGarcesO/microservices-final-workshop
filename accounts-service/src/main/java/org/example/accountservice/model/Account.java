package org.example.accountservice.model;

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
@Table("accounts")
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    private Long id;
    private String number;
    private String type;
    @Column("bank_id")
    private Long bankId;
    @Column("holder_name")
    private String holderName;
    private BigDecimal balance;
    @Column("created_at")
    private LocalDateTime createdAt;

}
