package com.syf.offerManagement.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.syf.offerManagement.entity.Roles;

@Repository
public interface roleRepository  extends JpaRepository<Roles, Integer>{

	Optional<Roles> findByRoleName(String roleName);
	
	

}
