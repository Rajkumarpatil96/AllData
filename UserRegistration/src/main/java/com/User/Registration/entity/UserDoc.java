package com.User.Registration.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_documents")
public class UserDoc {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int doc_id;
	@Column(name = "user_id")
	private String userId;
	@Column(name = "adhar_card")
	private String adharcard;
	@Column(name = "pan_card")
	private String pancard;
	@Column(name = "Photo")
	private String photo;

	@Override
	public String toString() {
		return "User_Doc [doc_id=" + doc_id + ", userid=" + userId + ", adharcard=" + adharcard + ", pancard=" + pancard
				+ ", photo=" + photo + "]";
	}

}
