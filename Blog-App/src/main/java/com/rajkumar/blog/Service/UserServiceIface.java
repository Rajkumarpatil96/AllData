package com.rajkumar.blog.Service;

import java.util.List;

import com.rajkumar.blog.Dto.UserDto;
import com.rajkumar.blog.entity.User;

public interface UserServiceIface {
UserDto	createUser(UserDto userDto  );
UserDto Updateuser(UserDto userDto,int userid);
User getUser(int userid);
void deleteUser(int userid);
 List<UserDto> getAllUser();
}
