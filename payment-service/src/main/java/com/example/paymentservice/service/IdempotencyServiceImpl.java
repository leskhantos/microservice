package com.example.paymentservice.service;

import com.example.paymentservice.domain.IdempotencyKey;
import com.example.paymentservice.enums.IdempotencyKeyStatus;
import com.example.paymentservice.exception.IdempotencyKeyExistsException;
import com.example.paymentservice.repository.IdempotencyRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class IdempotencyServiceImpl implements IdempotencyService {

    private final IdempotencyRepository repository;

    @Transactional
    @Override
    public void createPendingKey(String key) {
        var newKey = new IdempotencyKey(key, IdempotencyKeyStatus.PENDING);
        try {
            repository.saveAndFlush(newKey);
        } catch (DataIntegrityViolationException e) {
            throw new IdempotencyKeyExistsException("Key already exists", e);
        }
    }

    @Override
    public Optional<IdempotencyKey> getByKey(String key) {
        return repository.findById(key);
    }

    @Transactional
    @Override
    public void markAsCompleted(String key, String responseData, int statusCode) {
        var keyEntity = getByKey(key)
                .orElseThrow(() -> new EntityNotFoundException("Idempotency key not found: " + key));
        keyEntity.setStatus(IdempotencyKeyStatus.COMPLETED);
        keyEntity.setStatusCode(statusCode);
        keyEntity.setResponse(responseData);
        repository.save(keyEntity);
    }
}
