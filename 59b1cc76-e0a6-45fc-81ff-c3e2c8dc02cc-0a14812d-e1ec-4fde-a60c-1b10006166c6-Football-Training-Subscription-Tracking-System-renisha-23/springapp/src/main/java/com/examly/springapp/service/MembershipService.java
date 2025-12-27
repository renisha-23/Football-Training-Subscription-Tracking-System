package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;
import java.util.List;

@Service
public class MembershipService {
    
    
    private MembershipRepository membershipRepository;
    
    public Membership createMembership(Membership membership) {
        return membershipRepository.save(membership);
    }
    
    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }
    
    public Membership getMembershipById(Long id) {
        return membershipRepository.findById(id).orElse(null);
    }
    
    public Membership updateMembership(Membership membership) {
        return membershipRepository.save(membership);
    }
}