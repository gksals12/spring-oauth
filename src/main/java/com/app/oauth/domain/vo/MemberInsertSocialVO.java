package com.app.oauth.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//ID NUMBER CONSTRAINT PK_MEMBER PRIMARY KEY,
//MEMBER_EMAIL VARCHAR2(255) NOT NULL UNIQUE,
//MEMBER_PASSWORD VARCHAR2(255),
//MEMBER_PICTURE_PATH VARCHAR2(255),
//MEMBER_PICTURE_NAME VARCHAR2(255),
//MEMBER_NAME VARCHAR2(255),
//MEMBER_NICKNAME VARCHAR2(255),
//MEMBER_PROVIDER VARCHAR2(255)

@Data
public class MemberInsertSocialVO {
    private Long id;
    private String memberEmail;
    private String memberPicturePath;
    private String memberPictureName;
    private String memberName;
    private String memberNickName;
    private String memberProvider;

    {
        this.setMemberPicturePath("/default");
        this.setMemberPictureName("member.jpg");
        this.setMemberNickName("임시닉네임");
        this.setMemberProvider("local");
    }
}
