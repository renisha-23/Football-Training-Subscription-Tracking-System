package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Membership;
import com.examly.springapp.service.MembershipService;

@RestController
@RequestMapping("/api/membership")
public class MembershipController {
    
    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }
    
    @PostMapping
    public ResponseEntity<Membership> createMembership(@RequestBody Membership membership) {
        try {
            Membership saved = membershipService.createMembership(membership);
            return ResponseEntity.status(201).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Membership>> getAllMemberships() {
        try {
            List<Membership> memberships = membershipService.getAllMemberships();
            return ResponseEntity.status(200).body(memberships);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Membership> getMembershipById(@PathVariable Long id) {
        try {
            Membership membership = membershipService.getMembershipById(id);
            return ResponseEntity.status(200).body(membership);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Membership> updateMembership(@PathVariable Long id, @RequestBody Membership membership) {
        try {
            membership.setMembershipId(id);
            Membership updated = membershipService.updateMembership(membership);
            return ResponseEntity.status(200).body(updated);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}