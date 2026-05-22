package com.ba.entity;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;

@Document(value="blacklisted_token")
public class UserDocument {
	@Id
	private int Id;
	private String token;
	private LocalDateTime natural_expiry_date;
	private String username;
	public UserDocument() {
		super();
	}
	public UserDocument(int id, String token, LocalDateTime natural_expiry_date, String username) {
		super();
		Id = id;
		this.token = token;
		this.natural_expiry_date = natural_expiry_date;
		this.username = username;
	}
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public LocalDateTime getNatural_expiry_date() {
		return natural_expiry_date;
	}
	public void setNatural_expiry_date(LocalDateTime natural_expiry_date) {
		this.natural_expiry_date = natural_expiry_date;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	@Override
	public String toString() {
		return "UserDocument [Id=" + Id + ", token=" + token + ", natural_expiry_date=" + natural_expiry_date
				+ ", username=" + username + "]";
	}
	

}
