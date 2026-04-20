package com.demisemiquaver.wormsical.dto;

public record UserDto(
    String username,
    String preferredName,
    String email,
    String bio
) {
    
}
