package com.kh.secu.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.secu.auth.model.dto.LoginMemberDto;
import com.kh.secu.auth.model.service.LoginService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class LoginController {

	private final LoginService loginService;

	@PostMapping("/login") // insert 는 아니지만 비밀 번호 숨겨야하니깐
	public ResponseEntity<LoginMemberDto> login(@Valid @RequestBody LoginMemberDto lmd){
		loginService.login(lmd);
		return null;
	}

}
