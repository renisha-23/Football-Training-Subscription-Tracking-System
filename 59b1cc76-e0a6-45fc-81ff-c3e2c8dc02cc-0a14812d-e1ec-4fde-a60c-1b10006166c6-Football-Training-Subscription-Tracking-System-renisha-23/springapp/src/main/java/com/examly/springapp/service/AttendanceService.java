package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Attendance;
import com.examly.springapp.repository.AttendanceRepository;
import java.util.List;

@Service
public class AttendanceService {
    
    private AttendanceRepository attendanceRepository;
    
    public Attendance createAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }
    
    public List<Attendance> getAllAttendances() {
        return attendanceRepository.findAll();
    }
    
    public Attendance getAttendanceById(Long id) {
        return attendanceRepository.findById(id).orElse(null);
    }
    
    public Attendance updateAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }
}