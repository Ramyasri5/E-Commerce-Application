
package com.nareshit.demo.ServiceImpl;

import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nareshit.demo.Dto.UserDto;
import com.nareshit.demo.Entity.UserEntity;
import com.nareshit.demo.Exception.UserIdNotFoundException;
import com.nareshit.demo.Mapper.UserMapper;
import com.nareshit.demo.Repo.UserRepo;
import com.nareshit.demo.Service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepo userRepo;
	
	@Override
	public UserDto createUser(UserDto userDto) {
		//convert dto to entity
		UserEntity user=UserMapper.MapToUserUserEntity(userDto);
		//sav eth entity
		UserEntity saved=userRepo.save(user);
		//convert to entity to dto return dto
		return UserMapper.MapToUserDto(saved);
	}
	
	@Override
	public UserDto getUserById(Long id)
	{
		
		UserEntity user=userRepo.findById(id).
				orElseThrow(()->new UserIdNotFoundException("No User Exist With the Given Id"));
		return UserMapper.MapToUserDto(user);
		
	}
	
	@Override
	public List<UserDto> getAllUsers()
	{
		List<UserEntity> users=userRepo.findAll();
		return users.stream().map((user)->UserMapper.MapToUserDto(user))
				.collect(Collectors.toList());
	}

	@Override
	public UserDto login(String email,String password)
	{
		//to check email is exist in Db or not//
		//Optional may or may not contain//
		Optional<UserEntity> optionaluser=userRepo.findByEmail(email);
		if(optionaluser.isPresent()) //if exist
		{
			//get the entity
			UserEntity user=optionaluser.get();
			String dbpassword=new String(Base64.getDecoder().decode(user.getPassword()));
			if(dbpassword.equals(password))
			{
				return UserMapper.MapToUserDto(user);
			}
			else
			{
				throw new RuntimeException("Invalid password");
			}
		}
		else
		{
			throw new RuntimeException("User with email not found");
		}
	};

}
