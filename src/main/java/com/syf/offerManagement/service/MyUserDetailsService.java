package com.syf.offerManagement.service;

import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.syf.offerManagement.entity.Users;
import com.syf.offerManagement.model.UserPrincipal;
import com.syf.offerManagement.repo.UserRepo;

@Service
public class MyUserDetailsService  implements UserDetailsService {
	
	@Autowired
	private UserRepo userRepo;
	
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Users user = userRepo.findByEmailId(username);
		
		if(user==null) {
			throw new UsernameNotFoundException("user doesn't exist");
		}
		Set<SimpleGrantedAuthority> authorities = user.getRoles()
				.stream()
					.map(role->new SimpleGrantedAuthority("ROLE_"+role.getRoleName()))
					.collect(Collectors.toSet());
		
		
		return new UserPrincipal(user,authorities);
	}

}
