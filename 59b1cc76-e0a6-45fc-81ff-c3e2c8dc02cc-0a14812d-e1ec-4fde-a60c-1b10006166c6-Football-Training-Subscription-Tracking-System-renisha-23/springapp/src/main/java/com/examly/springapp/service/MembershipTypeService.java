package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import java.util.List;

@Service
public class MembershipTypeService {
    
    private final MembershipTypeRepository membershipTypeRepository;
    
    public MembershipTypeService(MembershipTypeRepository membershipTypeRepository) {
        this.membershipTypeRepository = membershipTypeRepository;
    }
    
    public MembershipType getMembershipTypeById(Long id) {
        return membershipTypeRepository.findById(id).orElse(null);
    }
    
    public MembershipType createMembershipType(MembershipType membershipType) {
        return membershipTypeRepository.save(membershipType);
    }
    
    public MembershipType updateMembershipType(MembershipType membershipType) {
        return membershipTypeRepository.save(membershipType);
    }
    
    public List<MembershipType> getAllMembershipTypes() {
        return membershipTypeRepository.findAll();
    }
    
    public List<MembershipType> getMembershipTypesByName(String typeName) {
        return membershipTypeRepository.findByTypeName(typeName);
    }
    
    public List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max) {
        return membershipTypeRepository.findByPriceRange(min, max);
    }
    
    public List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer duration) {
        return membershipTypeRepository.findByDurationGreaterThan(duration);
    }
    
    public List<MembershipType> getMembershipTypesByPriceLessThan(Double price) {
        return membershipTypeRepository.findByPriceLessThan(price);
    }
}