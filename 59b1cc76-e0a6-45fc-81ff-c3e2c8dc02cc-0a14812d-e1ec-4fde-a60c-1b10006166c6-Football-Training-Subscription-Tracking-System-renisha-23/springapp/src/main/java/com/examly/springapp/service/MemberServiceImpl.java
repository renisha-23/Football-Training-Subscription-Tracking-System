package com.examly.springapp.service;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService  {
    
    private final MemberRepository memberRepository;
    
    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }
    
    public List<Member> getMembers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return memberRepository.findAll(pageable).getContent();
    }
    
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }
    
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }
    
    public Member updateMember(Member member) {
        return memberRepository.save(member);
    }
    
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
}