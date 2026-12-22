package com.kh.secu.member.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class MemberVo {

	private String memberId;
	private String memberPwd;
	private String memberName;
	private String status;
	private Date createDate;
	private String role;
	
	public static MemberVo create(String memberId, String memberPwd, String memberName) {
		return MemberVo.builder()
			           .memberId(memberId)
			           .memberPwd(memberPwd)
			           .memberName(memberName)
			           .role("USER")
			           .build();
	}
}
