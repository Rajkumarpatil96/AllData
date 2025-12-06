package com.User.Registration.dto;

import java.io.Serializable;
import java.sql.Blob;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegistrationDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String userId;

	private String firstName;

	private String lastName;

	private String mobileNumber;

	private Date createdAt;

	private Date updatedAt;

	private String email;

	private String adharcard;

	private String pancard;

	private String photo;

	private List<String> emaiLlist;

	@Override
	public String toString() {
		return "UserRegistrationDto [userId=" + userId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", mobileNumber=" + mobileNumber + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt
				+ ", email=" + email + ", adharcard=" + adharcard + ", pancard=" + pancard + ", photo=" + photo
				+ ", emaiLlist=" + emaiLlist + "]";
	}

}
