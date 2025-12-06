package com.nexwave.track.service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nexwave.track.Repository.ApplicationRepository;
import com.nexwave.track.Repository.UserRepo;

import com.nexwave.track.entity.Application;
import com.nexwave.track.entity.Users;

@Service
public class UserService  {
	@Autowired
	ApplicationRepository applicationRepository;
	@Autowired
	UserRepo userRepo;
	//UsersRepository repository;
	Date d1 = new Date();

	public Users createUser(Users user) {

		d1.getTime();
		user.setStarttime(d1);
		
System.out.println(user.getUsername());
		return userRepo.save(user);

	}

	public Users updateuser(Users user, int id) {
		Users existuser = userRepo.findById(id).get();
		// user.setStartdate(existuser.getStartdate());
		existuser.setId(user.getId());
		//existuser.setApplication(user.getApplication());

		d1.getTime();
		existuser.setEndtime(d1);
		Date starttime = existuser.getStarttime();
		Date endtime = existuser.getEndtime();
		// SimpleDateFormat smpdate = new SimpleDateFormat("hh:mm:ss");
//	Date time1 = smpdate.parse(starttime);
		long duration = (endtime.getTime() - starttime.getTime());

		long difftime = TimeUnit.MILLISECONDS.toMinutes(duration);

		existuser.setDuration(difftime);

		return userRepo.save(existuser);

	}

	

	public Application Appupdate(Application app) {
		Application exapps = applicationRepository.findbyname(app.getApplicationName());

		app.setApplicationName(exapps.getApplicationName());
		app.setStartdate(exapps.getStartdate());

		return applicationRepository.newApp(app);
	}

	public void loginApp(Application app, int id) {
		System.out.println(id);
		 List<Users> applogin =userRepo.findAll();
		System.out.println(id);
		Users currentLoginUser = null;
		
		for (Users user : applogin) {
			if (user.getId() == id) {
				currentLoginUser = user;
			}

		}
		System.out.println(currentLoginUser);

		List<Application> apps = null;

		if (currentLoginUser != null) {
			apps = applogin.get(applogin.indexOf(currentLoginUser)).getApplication();
		}

		if (apps != null) {
			app.setStartdate(new Date());
			apps.add(app);
		} else {
			apps = new ArrayList<>();
			app.setStartdate(new Date());
			apps.add(app);
			currentLoginUser.setApplication(apps);
		}

	}

	public Users getbyId(int id) {
		return userRepo.findById(id).get();
	}

	
	public List<Users> getuser() {
		
		return userRepo.findAll();
	}

}
