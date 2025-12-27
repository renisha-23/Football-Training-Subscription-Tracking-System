package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repo;

    public PaymentServiceImpl(PaymentRepository repo) {
        this.repo = repo;
    }

    public Payment createPayment(Payment payment){
        return repo.save(payment);
    }

    public List<Payment> getAllPayments(){
        List<Payment> payments = repo.findAll();
        return payments;
    }

    public Payment getPaymentById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Payment updatePayment(Long id,Payment payment){
        Payment existingPayment = repo.findById(id).orElseThrow(()->new RuntimeException("Not Found"));
        existingPayment.setAmount(payment.getAmount());
        existingPayment.setPaymentDate(payment.getPaymentDate());
        return repo.save(existingPayment);
    }

}