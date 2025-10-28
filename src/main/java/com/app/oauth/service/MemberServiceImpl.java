package com.app.oauth.service;

import com.app.oauth.domain.dto.MemberResponseDTO;
import com.app.oauth.domain.vo.MemberInsertSocialVO;
import com.app.oauth.domain.vo.MemberVO;
import com.app.oauth.mapper.MemberMapper;
import com.app.oauth.repository.MemberDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberDAO memberDAO;

    //  이메일 중복 확인
    @Override
    public boolean existByMemberEmail(String memberEmail) {
        return false;
    }

    //  회원 가입
    @Override
    public Map<String, String> register(MemberVO memberVO) {
        return Map.of();
    }

    //  회원 가입 소셜
    @Override
    public Map<String, String> registerSocial(MemberInsertSocialVO memberInsertSocialVO) {
        return Map.of();
    }

    //  이메일로 아이디 조회
    @Override
    public Long getMemberIdByMemberEmail(String memberEmail) {
        return 0L;
    }

    //  회원 조회
    @Override
    public MemberResponseDTO getMemberById(Long id) {
        return null;
    }

    //  회원 정보 수정
    @Override
    public void modify(MemberVO memberVO) {

    }

    //  회원 탈퇴
    @Override
    public void withdraw(Long id) {

    }
}
