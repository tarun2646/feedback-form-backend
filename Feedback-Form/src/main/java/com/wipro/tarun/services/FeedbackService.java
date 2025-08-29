package com.wipro.tarun.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.tarun.entity.Feedback;
import com.wipro.tarun.repo.FeedbackRepository;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

   
    public Feedback createFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public Feedback getFeedbackById(Long id) {
        return feedbackRepository.findById(id)
            .orElseThrow();
    }

    public Feedback updateFeedback(Long id, Feedback feedback) {
        Feedback existing = getFeedbackById(id);
        existing.setName(feedback.getName());
        existing.setEmail(feedback.getEmail());
        existing.setSubject(feedback.getSubject());
        existing.setComments(feedback.getComments());
        return feedbackRepository.save(existing);
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }

    
}


