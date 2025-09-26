package com.ordermanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class Feedback {
	@RestController

	@RequestMapping("/feedback")

	public class FeedbackController {

	    @Autowired

	    private Feedback feedbackService;

	    @PostMapping

	    public Feedback submitFeedback(@RequestBody Feedback feedback) {

	        return feedbackService.submitFeedback(feedback);

	    }

	    @GetMapping

	    public List<Feedback> getAllFeedback() {

	        return feedbackService.getAllFeedback();

	    }

	    @GetMapping("/customer/{name}")

	    public List<Feedback> getFeedbackByCustomer(@PathVariable String name) {

	        return feedbackService.getFeedbackByCustomer(name);

	    }

	    @DeleteMapping("/{id}")

	    public String deleteFeedback(@PathVariable int id) {

	        feedbackService.deleteFeedback(id);

	        return "Feedback deleted successfully!";

	    }

	}

	public Feedback submitFeedback(Feedback feedback) {
		// TODO Auto-generated method stub
		return null;
	}

	public void deleteFeedback(int id) {
		// TODO Auto-generated method stub
		
	}

	public List<Feedback> getFeedbackByCustomer(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Feedback> getAllFeedback() {
		// TODO Auto-generated method stub
		return null;
	}
	 

}
