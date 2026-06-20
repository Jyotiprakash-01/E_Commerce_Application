package com.ecommerce.app.service;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecommerce.app.dto.UserRequestDto;
import com.ecommerce.app.dto.UserResponseDto;
import com.ecommerce.app.model.User;
import com.ecommerce.app.repository.UserRepository;

@Service
public class UserService {
	public UserRepository userRepository;
	public UserService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	public String getUserName(UserRequestDto request) {
		Optional<User> user=userRepository.findByEmail(request.getEmail());
		return user.get().getFirstName();
		
		
		
	}

}
