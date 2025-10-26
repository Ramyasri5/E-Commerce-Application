package com.nareshit.demo.Service;

import java.util.List;

import com.nareshit.demo.Dto.UserDto;

public interface UserService {

	 UserDto createUser(UserDto userDto);
	
	 UserDto getUserById(Long id);
	 
	 List<UserDto> getAllUsers();
	 
	 UserDto login(String email,String password);
	
}
