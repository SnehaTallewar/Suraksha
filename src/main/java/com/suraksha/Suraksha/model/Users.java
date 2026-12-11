package com.suraksha.Suraksha.model;
import jakarta.persistence.*;
@Entity
@Table(name = "users")
public class Users {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private int userId;
	@Column(name = "user_name", nullable = false)
	private String userName;
	@Column(name = "user_contact" ,  nullable = false , unique = true)
	private String userContact;
	@Column(name = "user_password" , nullable = false)
	private String userPassword;
	@Column(name = "user_email" ,  nullable = false , unique = true)
	private String userEmail;
	@Column(name = "current_lat")
	private Double currentLat;
	@Column(name = "current_long")
	private Double currentLong;
	public int getUser_id() {
		return userId;
	}
	public void setUser_id(int user_id) {
		this.userId = user_id;
	}
	public String getUser_name() {
		return userName;
	}
	public void setUser_name(String user_name) {
		this.userName = user_name;
	}
	public String getUser_contact() {
		return userContact;
	}
	public void setUser_contact(String user_contact) {
		this.userContact = user_contact;
	}
	public String getUser_password() {
		return userPassword;
	}
	public void setUser_password(String user_password) {
		this.userPassword = user_password;
	}
	public String getUser_email() {
		return userEmail;
	}
	public void setUser_email(String user_email) {
		this.userEmail = user_email;
	}
	public Double getCurrent_lat() {
		return currentLat;
	}
	public void setCurrent_lat(Double current_lat) {
		this.currentLat = current_lat;
	}
	public Double getCurrent_long() {
		return currentLong;
	}
	public void setCurrent_long(Double current_long) {
		this.currentLong = current_long;
	}
	

}
