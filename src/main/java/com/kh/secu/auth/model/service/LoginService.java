package com.kh.secu.auth.model.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.secu.auth.model.dao.LoginMapper;
import com.kh.secu.auth.model.dto.LoginMemberDto;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class LoginService {

	private final LoginMapper loginMapper;

	public void login(LoginMemberDto lmd) {
		//
	
	}
	

}
