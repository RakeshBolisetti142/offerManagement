package com.syf.offerManagement.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.syf.offerManagement.entity.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {

	Users findByEmailId(String username);
	

}
