package com.User.Registration.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name="User_Registration")
public class UserRegistration implements Serializable {
/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
@Column(name="user_ID")
private String userID;
@Column(name="first_Name")
private String firstName;
@Column(name="last_Name")
private String lastName;
@Column(name="mobile_Number")
private String  mobileNumber;
@Column(name="created_At")
private Date createdAt;
@Column(name="updated_At")
private Date updatedAt;
@Column(name="status")
private String status;
@Column(name="email")
private String email;
@Override
public String toString() {
	return "User_Registration [id=" + id + ", userID=" + userID + ", firstName=" + firstName + ", lastName=" + lastName
			+ ", mobileNumber=" + mobileNumber + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", status="
			+ status + "]";
}

}
