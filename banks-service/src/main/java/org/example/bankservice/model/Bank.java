package org.example.bankservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@Table("banks")
@NoArgsConstructor
@AllArgsConstructor
public class Bank {

    @Id
    private Long id;
    private String name;
    private String code;
    private String country;
    @Column("created_at")
    private LocalDateTime createdAt;
}
