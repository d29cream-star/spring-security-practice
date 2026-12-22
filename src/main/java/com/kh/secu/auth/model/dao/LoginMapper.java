package com.kh.secu.auth.model.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.secu.auth.model.dto.LoginMemberDto;

@Mapper
public interface LoginMapper {

	@Select("SELECT MEMBER_ID, MEMBER_PWD, MEMBER_NAME, ROLE, STATUS, CREATE_DATE FROM TB_MEMBER WHERE STATUS = 'N' AND MEMBER_ID = #{memberId}")
	public void login(LoginMemberDto lmd);

	
}
