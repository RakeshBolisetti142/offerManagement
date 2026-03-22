package com.syf.offerManagement.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.syf.offerManagement.entity.Roles;
import com.syf.offerManagement.entity.Users;
import com.syf.offerManagement.model.UserDto;
import com.syf.offerManagement.model.UserResponse;
import com.syf.offerManagement.repo.UserRepo;
import com.syf.offerManagement.repo.roleRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	private BCryptPasswordEncoder encoder;
	
	@Autowired
	private AuthenticationManager manager;
	
	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private roleRepository roleRepository;

	public UserResponse registerUser(UserDto userDto) {
		
		Users user = userDto.toUser();
		UserResponse userResponse = new UserResponse();
        Set<Roles> roles = new HashSet<>();
        if (userDto.getRoles() != null) {
            for (String roleName : userDto.getRoles()) {
                Roles role = roleRepository.findByRoleName(roleName)
                        .orElseThrow(() -> new RuntimeException("Invalid role: " + roleName));
                roles.add(role);
            }
        }
        user.setRoles(roles);

		
		Boolean isUserExist  = userRepo.findByEmailId(user.getEmailId())!=null;
		
		
		if(!isUserExist) {
			user.setPassword(encoder.encode(user.getPassword()));
			userRepo.save(user);
			userResponse.setStatusCode("200");
			userResponse.setMessage("Registered Succesfully");
			userDto.setPassword(null);
			userResponse.setData(userDto);
			
			
		}
		else {
			userResponse.setStatusCode("404");
			userResponse.setMessage("User already exist");
			
		}
		return userResponse;
	}

	public UserResponse verify(UserDto userDto) {
		
		Users user = userRepo.findByEmailId(userDto.getEmailId());
		
		List<String> roles = new ArrayList<String>();
		UserResponse userResponse = new UserResponse();
		
		if( user!=null && manager.authenticate(new UsernamePasswordAuthenticationToken(userDto.getEmailId(), userDto.getPassword())) != null ) {
			String token = jwtService.generateToken(userDto.getEmailId());
			userResponse.setStatusCode("200");
			userResponse.setMessage("Logged in successfully.");
			Map<String,Object> data = new HashMap<>();
			data.put("token",token);
			roles = user.getRoles().stream().map(role->role.getRoleName()).collect(Collectors.toList());
			data.put("role",roles );
			userResponse.setData(data);
			
		}
		else {
			userResponse.setStatusCode("401");
			userResponse.setMessage("Logged in unsuccessfull");
			
		}
		
		
		return userResponse;
		
		
		
	}


}
