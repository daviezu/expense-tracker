package com.ylw.expensetracker.user;

import com.ylw.expensetracker.common.exception.ErrorCode;
import com.ylw.expensetracker.common.service.BaseService;
import com.ylw.expensetracker.user.dto.UserRequest;
import com.ylw.expensetracker.user.dto.UserResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@Transactional
public class UserService extends BaseService<User> {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(
            UserRepository userRepository,
            UserMapper userMapper) {
        super(userRepository, ErrorCode.USER_NOT_FOUND);
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse findUserById(Long id) {
        log.info("Finding user with id : {}", id);
        return userMapper.toResponse(findById(id));
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        log.info("Updating user with id : {}", id);
        User existing = findById(id);
        existing.setName(request.getName());
        return userMapper.toResponse(save(existing));
    }
}