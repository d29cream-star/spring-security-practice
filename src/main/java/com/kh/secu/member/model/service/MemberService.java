package com.kh.secu.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.secu.exception.DuplicateMemberIdException;
import com.kh.secu.exception.FailInsertException;
import com.kh.secu.member.model.dao.MemberMapper;
import com.kh.secu.member.model.dto.MemberDto;
import com.kh.secu.member.model.vo.MemberVo;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService {

	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	public void insertMember(MemberDto member) {
		int count = memberMapper.checkMemberId(member.getMemberId());
		if(count > 0 ) {
			throw new DuplicateMemberIdException("중복된 아이디입니다.");
		}
		
		MemberVo m = MemberVo.create(member.getMemberId(), 
				                     passwordEncoder.encode(member.getMemberPwd()),
				                     member.getMemberName()); 
				
		int result = memberMapper.insertMember(m);
		
		if(result < 1) {
			throw new FailInsertException("회원가입 실패하였습니다.");
		}
		
	}
}
