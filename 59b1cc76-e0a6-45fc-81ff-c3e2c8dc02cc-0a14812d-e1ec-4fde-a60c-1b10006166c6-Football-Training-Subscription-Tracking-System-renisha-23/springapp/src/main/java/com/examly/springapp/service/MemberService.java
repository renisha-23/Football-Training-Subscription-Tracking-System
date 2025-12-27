package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Member;

public interface MemberService {
        public List<Member> getMembers(int page, int size);
        public Member createMember(Member member);
        public Member getMemberById(Long id);
        public Member updateMember(Member member);
        public List<Member> getAllMembers();



    
}
