package com.kh.secu.auth.model.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.token.TokenService;
import org.springframework.stereotype.Service;

import com.kh.secu.auth.model.dto.LoginMemberDto;

@Service
public class LoginService {

	private final TokenService tokenService;
	private final AuthenticationManager authenticationManager;
	
	public void login(LoginMemberDto lmd) {
		
		Authentication auth = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(lmd.getMemberId(),lmd.getMemberPwd()));
		
		
	}

}
