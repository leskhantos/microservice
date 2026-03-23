package com.example.paymentservice.domain;

import com.example.paymentservice.enums.IdempotencyKeyStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "idempotency_keys")
@Getter
@Setter
@NoArgsConstructor
public class IdempotencyKey {

    @Id
    private String key;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IdempotencyKeyStatus status;

    @Column(columnDefinition = "TEXT")
    private String response;

    private Integer statusCode;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    private void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public IdempotencyKey(String key, IdempotencyKeyStatus status) {
        this.key = key;
        this.status = status;
    }
}
