package com.keshav.authService.auth.mapper;

import com.keshav.authService.auth.dto.SignupResponse;
import com.keshav.authService.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    @Mapping(target = "userId", source = "id")
    @Mapping(target = "fullName", expression = "java(user.getFullName())")
    @Mapping(target = "emailVerificationRequired", constant = "true")
    SignupResponse toSignupResponse(User user);
}