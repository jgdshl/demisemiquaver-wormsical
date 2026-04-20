package com.demisemiquaver.wormsical.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demisemiquaver.wormsical.domain.User;
import com.demisemiquaver.wormsical.dto.ModelMapper;
import com.demisemiquaver.wormsical.dto.UserDto;
import com.demisemiquaver.wormsical.dto.UserRequestDto;
import com.demisemiquaver.wormsical.repositories.UserRepo;

@Service
public class UserService {

    @Autowired private UserRepo userRepo;
    @Autowired private ModelMapper modelMapper;
    
    public UserDto signUpNewUser(UserRequestDto userReqDto) {
        var user = new User();
        user.setUsername(userReqDto.username());
        user.setEmail(userReqDto.email());

        var savedUser = userRepo.save(user);

        return modelMapper.toUserDto(savedUser);
    }

    public Optional<UserDto> findByUsername(String username) {
        var result = userRepo.findByUsername(username);
        return result.isEmpty() 
            ? Optional.empty()
            : Optional.of(modelMapper.toUserDto(result.get()));
    }
}
