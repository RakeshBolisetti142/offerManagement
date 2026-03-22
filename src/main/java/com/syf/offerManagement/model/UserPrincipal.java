package com.syf.offerManagement.model;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.syf.offerManagement.entity.Users;

public class UserPrincipal implements UserDetails {
	
	private Users user;
	private Set<SimpleGrantedAuthority> authorities;
	
	public UserPrincipal(Users user,Set<SimpleGrantedAuthority> authorities) {
		this.user = user;
		this.authorities = authorities;
		
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return authorities;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getEmailId();
	}

}
