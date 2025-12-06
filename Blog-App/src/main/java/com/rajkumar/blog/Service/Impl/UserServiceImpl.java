package com.rajkumar.blog.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.rajkumar.blog.Dto.UserDto;
import com.rajkumar.blog.Service.UserServiceIface;
import com.rajkumar.blog.entity.User;
import com.rajkumar.blog.repository.UserRepository;

public class UserServiceImpl implements UserServiceIface{
	@Autowired
	UserRepository userRepository;
	
	@Override
	public UserDto createUser(UserDto userDto) {
		User user =new User();
		user.setAbout(userDto.getAbout());
		user.setEmail(userDto.getEmail());
		user.setId(userDto.getId());
		user.setName(userDto.getName());
		user.setPassword(userDto.getPassword());
		return user;
	}

	@Override
	public UserDto Updateuser(UserDto userDto, int userid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User getUser(int userid) {
		// TODO Auto-generated method stub
		
		return userRepository.findById(userid).get();
	}

	@Override
	public void deleteUser(int userid) {
		// TODO Auto-generated method stub
		userRepository.deleteById(userid);
		
		
	}

	@Override
	public List<UserDto> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}
	//converting from Dto to User
	private User dtoTouser(UserDto userdto)
	{  
		User user=new User();
		user.setName(userdto.getName());
		user.setId(userdto.getId());
		user.setEmail(userdto.getEmail());
		user.setPassword(userdto.getPassword());
		user.setAbout(userdto.getAbout());
		
		
			
		return user;
		
	}
	//converting from user to Dto
/**
 * @param user
 * @return
 */

public UserDto userToDto(User user)
{
	UserDto userDto=new UserDto();
	userDto.setId(user.getId());
	userDto.setName(user.getName());
	userDto.setEmail(user.getEmail());
	userDto.setPassword(user.getPassword());
	userDto.setAbout(user.getAbout());
	return userDto;
}
}
