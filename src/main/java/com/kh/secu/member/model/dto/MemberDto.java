package com.kh.secu.member.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class MemberDto {

	@NotBlank(message="필수 입력사항입니다.")
	@Pattern(regexp="^/[0-9a-zA-Z]*$/&", message="영어 숫자만 입력가능합니다.")
	@Size(min=4, max=8, message="4-8글자 입력가능합니다.")
	private String memberId;
	@NotBlank(message="필수 입력사항입니다.")
	@Pattern(regexp="^/[0-9a-zA-Z]*$/&", message="영어 숫자만 입력가능합니다.")
	@Size(min=4, max=8, message="4-8글자 입력가능합니다.")
	private String memberPwd;
	@NotBlank(message="필수 입력사항입니다.")
	@Size(min=4, max=8, message="4-8글자 입력가능합니다.")
	private String memberName;

}
