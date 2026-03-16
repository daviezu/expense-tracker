package com.ylw.expensetracker.user;

import com.ylw.expensetracker.user.dto.UserRequest;
import com.ylw.expensetracker.user.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    User toEntity(UserRequest request);
    UserResponse toResponse(User user);
}