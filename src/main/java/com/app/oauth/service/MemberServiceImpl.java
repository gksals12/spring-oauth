package com.app.oauth.service;

import com.app.oauth.domain.dto.MemberResponseDTO;
import com.app.oauth.domain.vo.MemberInsertSocialVO;
import com.app.oauth.domain.vo.MemberSocialVO;
import com.app.oauth.domain.vo.MemberVO;
import com.app.oauth.exception.MemberException;
import com.app.oauth.mapper.MemberMapper;
import com.app.oauth.repository.MemberDAO;
import com.app.oauth.util.JwtTokenUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberDAO memberDAO;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenUtil jwtTokenUtil;
    private final MemberSocialService memberSocialService;

    //  이메일 중복 확인
    @Override
    public boolean existByMemberEmail(String memberEmail) {
        return memberDAO.existsByMemberEmail(memberEmail);
    }

    //  회원 가입
    @Override
    public Map<String, String> register(MemberVO memberVO) {
        //  이메일 중복검사
        if(memberDAO.existsByMemberEmail(memberVO.getMemberEmail())) {
            throw new MemberException("이미 존재하는 이메일입니다");
        }

        //  비밀번호 암호화
        memberVO.setMemberPassword(passwordEncoder.encode(memberVO.getMemberPassword()));

        //  회원 가입
        memberDAO.save(memberVO);

        return Map.of();
    }

    //  회원 가입 소셜(비밀번호 없음)
    @Override
    public Map<String, String> registerSocial(MemberInsertSocialVO memberInsertSocialVO, MemberSocialVO  memberSocialVO) {
        Map<String,String> claim = new HashMap<>();
        Map<String, String> tokens = new HashMap<>();

        if(memberDAO.existsByMemberEmail(memberInsertSocialVO.getMemberEmail())) {
            throw new MemberException("이미 존재하는 이메일 입니다");
        }

        //  회원 가입
        memberDAO.saveSocialMember(memberInsertSocialVO);

        //  가입한 회원 정보
        String memberEmail = memberInsertSocialVO.getMemberEmail();

        Long memberId = memberDAO.findIdByMemberEmail(memberEmail);

        claim.put("memberEmail",memberEmail);
        String refreshToken = jwtTokenUtil.generateRefreshToken(claim);
        String accessToken = jwtTokenUtil.generateAccessToken(claim);

        memberSocialVO.setMemberId(memberId);
        memberSocialService.registerMemberSocial(memberSocialVO);

        tokens.put("refreshToken",refreshToken);
        tokens.put("accessToken",accessToken);

        return  tokens;
    }

    //  이메일로 아이디 조회
    @Override
    public Long getMemberIdByMemberEmail(String memberEmail) {
        return memberDAO.findIdByMemberEmail(memberEmail);
    }

    //  회원 조회
    @Override
    public MemberResponseDTO getMemberById(Long id) {
        return memberDAO.findById(id).map(MemberResponseDTO::new).orElseThrow(() -> new MemberException("회원 조회 실패"));
    }

    //  회원 정보 수정
    @Override
    public void modify(MemberVO memberVO) {
        memberDAO.update(memberVO);
    }

    //  회원 탈퇴
    @Override
    public void withdraw(Long id) {
        memberDAO.delete(id);
    }
}
