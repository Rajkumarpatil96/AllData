package com.User.Registration.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.User.Registration.dto.UserRegistrationDto;
import com.User.Registration.entity.UserDoc;
import com.User.Registration.entity.UserEmails;
import com.User.Registration.entity.UserRegistration;
import com.User.Registration.repository.UserEmailsRepository;
import com.User.Registration.repository.UserRegistrationRepository;
import com.User.Registration.repository.UserdocumentRepository;
import com.User.Registration.util.ApiResponse;

@Service
public class UserRegistrationImpl implements UserRegistrationIface {
	@Autowired
	UserRegistrationRepository registrationRepository;
	@Autowired
	UserdocumentRepository userdocumentRepository;
	@Autowired
	UserEmailsRepository userEmailsRepository;

	@Override
	public ApiResponse registerUser(UserRegistrationDto userRegistrationDto) {
		try {
			if (userRegistrationDto != null) {

				UserRegistration registration = new UserRegistration();
				userRegistrationDto.setCreatedAt(new Date());
				registration.setCreatedAt(userRegistrationDto.getCreatedAt());
				registration.setFirstName(userRegistrationDto.getFirstName());
				registration.setLastName(userRegistrationDto.getLastName());
				registration.setMobileNumber(userRegistrationDto.getMobileNumber());
				registration.setEmail(userRegistrationDto.getEmail());
				registration.setStatus("REGISTERED");
				registration.setUserID(UUID.randomUUID().toString());
				registrationRepository.save(registration);

				UserDoc doc = new UserDoc();
				doc.setUserId(registration.getUserID());

				doc.setAdharcard(userRegistrationDto.getAdharcard());
				doc.setPancard(userRegistrationDto.getPancard());
				doc.setPhoto(userRegistrationDto.getPhoto());
				userdocumentRepository.save(doc);

				List<UserEmails> emailList = new ArrayList<>();
				for (String email : userRegistrationDto.getEmaiLlist()) {
					UserEmails emails = new UserEmails();
					emails.setUserId(registration.getUserID());
					emails.setEmaiLlist(email);
					emailList.add(emails);
				}

				userEmailsRepository.saveAll(emailList);
				return new ApiResponse("user Registered Successfully", true, registration);
			} else {
				return new ApiResponse("User registration not successfull", false, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}

	}

	@Override
	public ApiResponse updateUser(UserRegistrationDto userRegistrationDto) {
		try {
			if (userRegistrationDto != null) {
				UserRegistration existUser = registrationRepository.getUserByUserId(userRegistrationDto.getUserId());
				UserRegistration registration = new UserRegistration();
				userRegistrationDto.setUpdatedAt(new Date());
				registration.setId(existUser.getId());
				registration.setCreatedAt(existUser.getCreatedAt());
				registration.setUpdatedAt(userRegistrationDto.getUpdatedAt());
				registration.setFirstName(userRegistrationDto.getFirstName());
				registration.setLastName(userRegistrationDto.getLastName());
				registration.setMobileNumber(userRegistrationDto.getMobileNumber());
				registration.setStatus(existUser.getStatus());
				registration.setUserID(existUser.getUserID());
				registrationRepository.save(registration);
				return new ApiResponse("user updated Successfully", true, registration);
			} else {
				return new ApiResponse("User updated not succesfull", false, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}

	}

	@Override
	public ApiResponse getUserById(int id) {
		try {
			UserRegistration existuser = registrationRepository.findById(id).get();
			if (existuser != null) {
				return new ApiResponse("data Fetched successfully", true, existuser);
			} else {
				return new ApiResponse("data not present these id", false, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}

	}

	@Override
	public ApiResponse deleteUserById(int id) {
		try {
			registrationRepository.deleteById(id);
			return new ApiResponse("deleted Succesfully", true, null);
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}

	}
	public ApiResponse findByuserId(String userId) {
	try
	{
		 UserRegistration user = registrationRepository.getUserByUserId(userId);
		 System.out.println(user);
		return new ApiResponse("data fetched success", true, user);
	}catch(Exception e){
		return new ApiResponse(e.getMessage(), false, null);
	}
	}
}
