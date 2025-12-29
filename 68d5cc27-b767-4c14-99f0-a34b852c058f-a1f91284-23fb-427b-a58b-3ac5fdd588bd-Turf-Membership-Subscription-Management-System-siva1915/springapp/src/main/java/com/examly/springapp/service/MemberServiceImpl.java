package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import java.util.List;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member existing = memberRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(member.getName());
            existing.setEmail(member.getEmail());
            return memberRepository.save(existing);
        }

        return null;
    }
    @Override
public List<Member> getMembersByPage(int page, int size) {
    return memberRepository
            .findAll(PageRequest.of(page, size))
            .getContent();
}

}
