package com.skillsphere.security.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.skillsphere.auth.entity.User;
import com.skillsphere.auth.entity.UserRole;
import com.skillsphere.auth.repository.UserRepository;
import com.skillsphere.auth.repository.UserRoleRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
	
	@Autowired
    private UserRepository userRepository;
	@Autowired
    private UserRoleRepository userRoleRepository;

	@Override
	@Transactional(readOnly = true)
	public UserDetails loadUserByUsername(String email)
	        throws UsernameNotFoundException {

	    User user = userRepository.findByEmailIgnoreCase(email)
	            .orElseThrow(() ->
	                    new UsernameNotFoundException(
	                            "User not found with email: " + email
	                    )
	            );

	    List<GrantedAuthority> authorities =
	            userRoleRepository.findAllByUserId(user.getId())
	                    .stream()
	                    .map(UserRole::getRole)
	                    .map(role -> new SimpleGrantedAuthority(
	                            "ROLE_" + role.getName().name()
	                    ))
	                    .map(authority -> (GrantedAuthority) authority)
	                    .toList();

	    return org.springframework.security.core.userdetails.User
	            .withUsername(user.getEmail())
	            .password(user.getPassword())
	            .authorities(authorities)
	            .disabled(!Boolean.TRUE.equals(user.getEnabled()))
	            .build();
	}
}