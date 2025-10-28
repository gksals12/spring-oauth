package com.app.oauth.domain.mapper;

import com.app.oauth.domain.vo.MemberInsertSocialVO;
import com.app.oauth.domain.vo.MemberVO;
import com.app.oauth.mapper.MemberMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class MemberMapperTest {

    @Autowired
    private MemberMapper memberMapper;

    @Test
    void insert() {
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("test456@gmail.com");
        memberVO.setMemberPassword("1234");
        memberVO.setMemberName("이순신");
        memberMapper.insert(memberVO);
    }

    @Test
    void insertSocial() {
        MemberInsertSocialVO memberInsertSocialVO = new MemberInsertSocialVO();
        memberInsertSocialVO.setMemberEmail("test789@gmail.com");
        memberInsertSocialVO.setMemberName("장보고");
        memberMapper.insertSocial(memberInsertSocialVO);
    }

    @Test
    void select() {
        log.info("{}",memberMapper.select(1L));
    }

    @Test
    void selectIdByEmail() {
        log.info("{}", memberMapper.selectIdByEmail("test123@gmail.com"));
    }

    @Test
    void selectAll() {
        log.info("{}", memberMapper.selectAll());
    }

    @Test
    void existByMemberEmail() {
        log.info("{}", memberMapper.existByMemberEmail("test456@gmail.com"));
    }

    @Test
    void update() {
        MemberVO memberVO = new MemberVO();
        memberVO.setId(1L);
        memberVO.setMemberName("업데이트홍길동");
        memberMapper.update(memberVO);
    }

    @Test
    void delete() {
        memberMapper.delete(1L);
    }
}