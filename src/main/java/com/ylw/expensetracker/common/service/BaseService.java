package com.ylw.expensetracker.common.service;

import com.ylw.expensetracker.common.contract.Activatable;
import com.ylw.expensetracker.common.contract.Ownable;
import com.ylw.expensetracker.common.contract.SoftDeletable;
import com.ylw.expensetracker.common.exception.BusinessException;
import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.common.exception.ResourceNotFoundException;
import com.ylw.expensetracker.common.repository.BaseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Transactional
public abstract class BaseService<T> {

    private final BaseRepository<T> repository;
    private final ErrorCode errorCode;

    protected BaseService(
            BaseRepository<T> repository,
            ErrorCode errorCode) {
        this.repository = repository;
        this.errorCode = errorCode;
    }

    public T findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(errorCode, id)
                );
    }

    public T save(T entity) {
        return repository.save(entity);
    }

    public void delete(Long id) {
        T entity = findById(id);
        if (entity instanceof SoftDeletable softDeletable) {
            softDeletable.setIsDeleted(true);
            repository.save(entity);
        } else {
            throw new BusinessException(ErrorCode.DELETION_NOT_SUPPORTED);
        }
    }

    protected void validateOwnership(T entity, Long requesterId) {
        if (entity instanceof Ownable ownable) {
            Long ownerId = ownable.getUserId();
            if (ownerId == null) {
                return;
            }

            if (!ownable.getUserId().equals(requesterId)) {
                throw new BusinessException(ErrorCode.UNAUTHORIZED_ACCESS);
            }
        }
    }

    public void activate(Long id) {
        T entity = findById(id);
        if (entity instanceof Activatable activatable) {
            activatable.setIsActive(true);
            repository.save(entity);
        } else {
            throw new BusinessException(ErrorCode.ACTIVATION_NOT_SUPPORTED);
        }
    }

    public void deactivate(Long id) {
        T entity = findById(id);
        if (entity instanceof Activatable activatable) {
            activatable.setIsActive(false);
            repository.save(entity);
        } else {
            throw new BusinessException(ErrorCode.ACTIVATION_NOT_SUPPORTED);
        }
    }
}