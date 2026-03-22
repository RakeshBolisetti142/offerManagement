package com.syf.offerManagement.model;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.syf.offerManagement.entity.Users;
import com.syf.offerManagement.enums.AccountStatus;

public class UserDto {
	
	private String fname;

	private String lName;

	private String emailId;

	private String password;
	
	private AccountStatus accountStatus;
	
	
	private Set<String> roles;
	
	
	public UserDto() {
		super();
	}

	public UserDto(String fname, String lName, String emailId, String password) {
		super();
		this.fname = fname;
		this.lName = lName;
		this.emailId = emailId;
		this.password =  password;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password =  password;
	}
	
	

	public AccountStatus getAccountStatus() {
		return accountStatus;
	}

	public void setAccountStatus(AccountStatus accountStatus) {
		this.accountStatus = accountStatus;
	}

	public Set<String> getRoles() {
		return roles;
	}

	public void setRoles(Set<String> roles) {
		this.roles = roles;
	}

	public Users toUser() {
		
		return new Users(getFname(),getlName(),getEmailId(),getPassword(),getAccountStatus());
		
	}
	
	

}
