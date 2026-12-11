package com.suraksha.Suraksha.model;

import jakarta.persistence.*;
@Entity
@Table(name = "trusted_contacts")
public class trustedContacts {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "contact_id")
	private int contact_id;
	@Column(name = "contact_name" , nullable = false)
	private String contact_name;
	@Column(name = "user_relationship")
	private String user_relationship;
	@Column(name = "contact_phone" , nullable = false , unique = true)
	private String contact_phone;
	@ManyToOne
	@JoinColumn(name = "user_id")
	private Users user;
	
	public int getContact_id() {
		return contact_id;
	}
	public void setContact_id(int contact_id) {
		this.contact_id = contact_id;
	}
	public String getContact_name() {
		return contact_name;
	}
	public void setContact_name(String contact_name) {
		this.contact_name = contact_name;
	}
	public String getUser_relationship() {
		return user_relationship;
	}
	public void setUser_relationship(String user_relationship) {
		this.user_relationship = user_relationship;
	}
	public String getContact_phone() {
		return contact_phone;
	}
	public void setContact_phone(String contact_phone) {
		this.contact_phone = contact_phone;
	}
	public Users getUser() {
		return user;
	}
	public void setUser(Users user) {
		this.user = user;
	}
}
