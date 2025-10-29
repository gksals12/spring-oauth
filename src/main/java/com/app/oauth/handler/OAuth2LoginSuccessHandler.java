package com.app.oauth.handler;

import com.app.oauth.domain.dto.MemberResponseDTO;
import com.app.oauth.service.MemberService;
import com.app.oauth.util.JwtTokenUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class OAuth2LoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final MemberService memberService;
    private final JwtTokenUtil jwtTokenUtil;
    private final RedisTemplate redisTemplate;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        if(authentication instanceof OAuth2AuthenticationToken authToken){
            OAuth2User user = authToken.getPrincipal();
            Map<String, Object> attributes = new HashMap<>();
            String memberProvider = authToken.getAuthorizedClientRegistrationId();
            String memberEmail = null;
            String memberName = null;
            String memberProvideId = null;
            Long memberId = null;
            Map<String, String> tokens = new HashMap<String, String>();

            //  어디로 들어왔는지
            if(memberProvider.equals("google")){
                memberEmail = (String)attributes.get("email");
                memberName = (String)attributes.get("name");
                memberProvideId = (String)attributes.get("sub");
            }else if(memberProvider.equals("naver")){
                memberEmail = (String)attributes.get("email");
                memberName = (String)attributes.get("name");
                memberProvideId = (String)attributes.get("id");
            }else if(memberProvider.equals("kakao")){
                memberEmail = (String)attributes.get("email");
                memberName = (String)attributes.get("nickname");
                memberProvideId = (String)attributes.get("id");
            }

            //  이미 회원가입인지
            if(memberService.existByMemberEmail(memberEmail)){
                memberId = memberService.getMemberIdByMemberEmail(memberEmail);
                MemberResponseDTO foundMember = memberService.getMemberById(memberId);
                //  어디로 접속했는지

                //  이미 회원가입이라면 토큰 발급

            }else{
                //  신규 회원가입이 토큰 발급

            }

            //  redis로 토큰 저장
            //  프론트로 react로 리다이렉트
            log.info("user {}", user);
        }
    }
}
