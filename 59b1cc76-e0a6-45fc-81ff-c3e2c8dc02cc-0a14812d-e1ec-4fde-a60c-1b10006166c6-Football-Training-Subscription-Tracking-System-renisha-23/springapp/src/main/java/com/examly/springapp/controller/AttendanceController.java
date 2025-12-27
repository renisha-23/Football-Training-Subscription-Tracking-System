package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Attendance;
import com.examly.springapp.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }
    
    @PostMapping
    public ResponseEntity<Attendance> createAttendance(@RequestBody Attendance attendance) {
        try {
            Attendance saved = attendanceService.createAttendance(attendance);
            return ResponseEntity.status(201).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Attendance>> getAllAttendances() {
        try {
            List<Attendance> attendances = attendanceService.getAllAttendances();
            return ResponseEntity.status(200).body(attendances);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Attendance> getAttendanceById(@PathVariable Long id) {
        try {
            Attendance attendance = attendanceService.getAttendanceById(id);
            return ResponseEntity.status(200).body(attendance);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Attendance> updateAttendance(@PathVariable Long id, @RequestBody Attendance attendance) {
        try {
            attendance.setAttendanceId(id);
            Attendance updated = attendanceService.updateAttendance(attendance);
            return ResponseEntity.status(200).body(updated);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}