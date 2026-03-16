package com.ylw.expensetracker.user;

import com.ylw.expensetracker.common.repository.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends BaseRepository<User> {

    Optional<User> findByEmail(String email);
    Optional<User> findByIdAndIsDeletedFalse(Long id);
    boolean existsByEmail(String email);
}