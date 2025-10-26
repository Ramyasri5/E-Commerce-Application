package com.nareshit.demo.Mapper;

import java.util.Base64;
import com.nareshit.demo.Dto.UserDto;
import com.nareshit.demo.Entity.UserEntity;

public class UserMapper { 
		
	 //convert entity to dto
		public static UserDto MapToUserDto(UserEntity user)
		{
			if(user==null)
			{
				return null;
			}
			//fecthing values from entity and then passing them to new userDto object//
			 return new UserDto(
			            user.getId(),
			            user.getFirstname(),
			            user.getLastname(),
			            user.getEmail(),
			            user.getPassword(),
			            user.getMobile()
			        );
		}
		
		//convert Dto to Entity
		public static UserEntity MapToUserUserEntity(UserDto userDto)
		{
			if(userDto==null)
			{
				return null;
			}
			
			//fecthing values from  dto and passing to entity//
			UserEntity user=new UserEntity();
				user.setId(null);
				user.setFirstname(userDto.getFirstname());
				user.setLastname(userDto.getLastname());
				user.setEmail(userDto.getEmail());
				user.setPassword(Base64.getEncoder().encodeToString(userDto.getPassword().getBytes()));
				user.setMobile(userDto.getMobile());
				return user;
		}
	}

