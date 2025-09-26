package com.ordermanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ordermanagement.controller.Feedback;
import com.ordermanagement.repository.Repository.FeedbackRepository;

@Service
public class FeedbackService {
   @Autowired
   private FeedbackRepository feedbackRepository;
   public Feedback submitFeedback(Feedback feedback) {
       return feedbackRepository.save(feedback);
   }
   public List<Feedback> getAllFeedback() {
       return feedbackRepository.findAll();
   }
   public List<Feedback> getFeedbackByCustomer(String name) {
       return feedbackRepository.findByCustomerName(name);
   }
   public void deleteFeedback(int id) {
       feedbackRepository.deleteById(id);
   }
}