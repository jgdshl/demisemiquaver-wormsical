package com.demisemiquaver.wormsical.dto;

import org.springframework.stereotype.Component;

import com.demisemiquaver.wormsical.domain.User;

@Component
public class ModelMapper {
    public UserDto toUserDto(User user) {
        return new UserDto(
            user.getUsername(),
            user.getName(),
            user.getEmail(),
            user.getBio()
        );
    }
    
}
