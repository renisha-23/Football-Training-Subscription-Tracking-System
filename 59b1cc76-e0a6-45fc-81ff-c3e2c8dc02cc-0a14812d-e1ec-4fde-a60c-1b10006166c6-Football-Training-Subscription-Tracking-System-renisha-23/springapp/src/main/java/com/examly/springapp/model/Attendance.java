package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Attendance {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long attendanceId;

  
  @ManyToOne
  @JoinColumn(name = "member_id")
  private Member member;
  
  private String date;

  private String checkInTime;

  private String checkOutTime;

  

  public Attendance() {
  }



  public Attendance(Long attendanceId, Member member, String date, String checkInTime, String checkOutTime) {
    this.attendanceId = attendanceId;
    this.member = member;
    this.date = date;
    this.checkInTime = checkInTime;
    this.checkOutTime = checkOutTime;
  }



  public Long getAttendanceId() {
    return attendanceId;
  }



  public void setAttendanceId(Long attendanceId) {
    this.attendanceId = attendanceId;
  }



  public Member getMember() {
    return member;
  }



  public void setMember(Member member) {
    this.member = member;
  }



  public String getDate() {
    return date;
  }



  public void setDate(String date) {
    this.date = date;
  }



  public String getCheckInTime() {
    return checkInTime;
  }



  public void setCheckInTime(String checkInTime) {
    this.checkInTime = checkInTime;
  }



  public String getCheckOutTime() {
    return checkOutTime;
  }



  public void setCheckOutTime(String checkOutTime) {
    this.checkOutTime = checkOutTime;
  }

  
  
}
