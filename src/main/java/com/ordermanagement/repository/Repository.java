package com.ordermanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ordermanagement.controller.Feedback;

public class Repository {
	public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
		   List<Feedback> findByCustomerName(String customerName);
		}

}
