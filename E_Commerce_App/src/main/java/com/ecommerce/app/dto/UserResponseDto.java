package com.ecommerce.app.dto;

import lombok.Data;

@Data
public class UserResponseDto {
	private String name;
	public UserResponseDto(String name) {
		this.name=name;
	}
	

}
