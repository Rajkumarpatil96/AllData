package com.nexwave.track;

import java.util.Iterator;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.nexwave.track.Repository.UsersRepository;
import com.nexwave.track.entity.Users;

@SpringBootTest
class UserLogInoguttrackApplicationTests {
@Autowired
UsersRepository user;
	@Test
	void contextLoads() {
	}
@Test
void find()
{
	List<Users> all = user.getAlluser();
	Iterator<Users> it = all.iterator();
	while(it.hasNext())
	{
		System.out.println(it.next());
	}
}
}
