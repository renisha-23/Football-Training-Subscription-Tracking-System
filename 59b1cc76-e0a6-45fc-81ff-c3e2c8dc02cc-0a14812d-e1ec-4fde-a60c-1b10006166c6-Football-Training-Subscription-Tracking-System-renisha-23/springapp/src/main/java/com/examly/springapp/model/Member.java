package com.examly.springapp.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Member {

  @Id
  @GeneratedValue(strategy =GenerationType.IDENTITY)
  private Long memberId;
  
  private String name;

  private String email;

  @OneToMany(mappedBy = "member",cascade = CascadeType.ALL)
  @JsonIgnore
  private List<Membership>memberships;

  @OneToMany(mappedBy = "member",cascade= CascadeType.ALL)
  @JsonIgnore
  private List<Attendance>attendancesList;


  @OneToMany(mappedBy = "member",cascade = CascadeType.ALL)
  @JsonIgnore
  private List<Payment>paymentsList;


  public Member() {
  }

  public Member(Long memberId, String name, String email) {
    this.memberId = memberId;
    this.name = name;
    this.email = email;
  }

  public Long getMemberId() {
    return memberId;
  }

  public void setMemberId(Long memberId) {
    this.memberId = memberId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  

  
}
