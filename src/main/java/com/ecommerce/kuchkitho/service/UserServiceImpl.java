package com.ecommerce.kuchkitho.service;


import com.ecommerce.kuchkitho.error.CommonError;
import com.ecommerce.kuchkitho.model.LoginUser;
import com.ecommerce.kuchkitho.model.Role;
import com.ecommerce.kuchkitho.model.User;
import com.ecommerce.kuchkitho.repository.RoleRepository;
import com.ecommerce.kuchkitho.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;


@Service(value = "userService")
public class UserServiceImpl implements UserDetailsService, UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	 @Autowired
	 private RoleRepository roleRepository;


	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByUsername(username);
		if(user == null){
			throw new UsernameNotFoundException("Invalid username or password.");
		}
		return new org.springframework.security.core.userdetails.User(user.getUsername(), "", getAuthority(user));
	}

	private Set<SimpleGrantedAuthority> getAuthority(User user) {
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
		user.getRoles().forEach(role -> {
			
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getName()));
		});
		return authorities;
		
	}

	public List<User> findAll() {
		List<User> list = new ArrayList<>();
		userRepository.findAll().iterator().forEachRemaining(list::add);
		return list;
	}

	@Override
	public void delete(long id) {
		userRepository.deleteById(id);
	}

	@Override
	public User findOne(String username) {
		return userRepository.findByUsername(username);
	}

	@Override
	public User findById(Long id) {
		return userRepository.findById(id).get();
	}

	@Override
    public Object save(LoginUser user, Set<Role> Roles) {
		
		
	   if (userRepository.findByUsername(user.getUsername())==null) {
		   
		   User newUser = new User();
		    newUser.setUsername(user.getUsername());
		    
		    for (Role role:Roles) {
		    	if (roleRepository.findByName(role.getName())==null) {
		    		roleRepository.save(role);
		    	}
		    }
		    
		    Set <Role> saveRole= new HashSet<>();
		    for (Role role:Roles) {
		    	saveRole.add(roleRepository.findByName(role.getName()));
		    }
		    
		    newUser.setRoles(saveRole);
	    
	        
	       return userRepository.save(newUser);
	      
	   }
	   
	   CommonError cr = new CommonError();
	   cr.setMessage("User Already exist");
	   return cr;
    }
}
