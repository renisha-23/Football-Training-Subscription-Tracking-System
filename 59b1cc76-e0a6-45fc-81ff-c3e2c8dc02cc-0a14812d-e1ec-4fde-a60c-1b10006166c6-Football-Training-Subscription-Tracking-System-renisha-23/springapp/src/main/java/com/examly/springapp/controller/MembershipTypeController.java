package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
    
    private final MembershipTypeService membershipTypeService;

    public MembershipTypeController(MembershipTypeService membershipTypeService) {
        this.membershipTypeService = membershipTypeService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        try {
            MembershipType type = membershipTypeService.getMembershipTypeById(id);
            return ResponseEntity.status(200).body(type);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        try {
            MembershipType saved = membershipTypeService.createMembershipType(membershipType);
            return ResponseEntity.status(201).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        try {
            membershipType.setTypeId(id);
            MembershipType updated = membershipTypeService.updateMembershipType(membershipType);
            return ResponseEntity.status(200).body(updated);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAllMembershipTypes() {
        try {
            List<MembershipType> types = membershipTypeService.getAllMembershipTypes();
            return ResponseEntity.status(200).body(types);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @GetMapping("/name/{typeName}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String typeName) {
        try {
            List<MembershipType> types = membershipTypeService.getMembershipTypesByName(typeName);
            if (types.isEmpty()) {
                return ResponseEntity.status(204).body("No membership types found");
            }
            return ResponseEntity.status(200).body(types);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @GetMapping("/price")
    public ResponseEntity<?> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        try {
            List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceRange(min, max);
            if (types.isEmpty()) {
                return ResponseEntity.status(204).body("No membership types found");
            }
            return ResponseEntity.status(200).body(types);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer duration) {
        try {
            List<MembershipType> types = membershipTypeService.getMembershipTypesByDurationGreaterThan(duration);
            if (types.isEmpty()) {
                return ResponseEntity.status(204).body("No membership types found with duration greater than " + duration);
            }
            return ResponseEntity.status(200).body(types);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        try {
            List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceLessThan(price);
            if (types.isEmpty()) {
                return ResponseEntity.status(204).body("No membership types found");
            }
            return ResponseEntity.status(200).body(types);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
}