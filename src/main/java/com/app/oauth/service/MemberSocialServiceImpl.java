package com.app.oauth.service;

import com.app.oauth.domain.vo.MemberSocialVO;
import com.app.oauth.repository.MemberSocialDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class MemberSocialServiceImpl implements MemberSocialService {

    private final MemberSocialDAO memberSocialDAO;

    @Override
    public void registerMemberSocial(MemberSocialVO memberSocialVO) {
        memberSocialDAO.save(memberSocialVO);
    }

    @Override
    public List<String> getAllProvidersById(Long id) {
       return memberSocialDAO.findSocialProviderById(id);
    }
}
