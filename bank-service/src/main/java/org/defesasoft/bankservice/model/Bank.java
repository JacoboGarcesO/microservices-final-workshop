package org.defesasoft.bankservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("banks")
public class Bank {

    @Id
    private Long bankId;
    private String name;
    private String country;

    public Bank() {
    }

    public Bank(Long bankId, String name, String country) {
        this.bankId = bankId;
        this.name = name;
        this.country = country;
    }

    public Long getBankId() {
        return bankId;
    }

    public void setBankId(Long bankId) {
        this.bankId = bankId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
