package com.User.Registration.service;

import com.User.Registration.dto.UserRegistrationDto;
import com.User.Registration.util.ApiResponse;

public interface UserRegistrationIface {
	ApiResponse registerUser(UserRegistrationDto userRegistrationDto);
	ApiResponse updateUser(UserRegistrationDto userRegistrationDto);
	ApiResponse getUserById(int id);
	ApiResponse deleteUserById(int id);

}
