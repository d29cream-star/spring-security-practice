package com.kh.secu.member.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.secu.member.model.vo.MemberVo;

@Mapper
public interface MemberMapper {

	@Select("SELECT COUNT(*) FROM TB_MEMBER WHERE MEMBER_ID = #{memberId} AND STATUS = 'N'")
	public int checkMemberId(String memberId);
	
	@Insert("INSERT INTO TB_MEMBER(MEMBER_ID, MEMBER_PWD, MEMBER_NAME) VALUES (#{memberId}, #{memberPwd}, #{memberName})")
	public int insertMember(MemberVo m);


}
