package com.example.feedback.controller;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    // SAVE FEEDBACK

    @PostMapping("/saveFeedback")
    public String saveFeedback(@ModelAttribute Feedback feedback) {

        feedbackRepository.save(feedback);

        return "redirect:/feedback";
    }

    // ADMIN DASHBOARD

    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        model.addAttribute("feedbackList",
                feedbackRepository.findAll());

        return "admin";
    }

    // DELETE FEEDBACK

    @GetMapping("/deleteFeedback/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        feedbackRepository.deleteById(id);

        return "redirect:/admin";
    }

    // EDIT FEEDBACK PAGE

    @GetMapping("/editFeedback/{id}")
    public String editFeedback(@PathVariable Long id,
                               Model model) {

        Feedback feedback =
                feedbackRepository.findById(id).orElse(null);

        model.addAttribute("feedback", feedback);

        return "edit-feedback";
    }

    // UPDATE FEEDBACK

    @PostMapping("/updateFeedback")
    public String updateFeedback(@ModelAttribute Feedback feedback) {

        feedbackRepository.save(feedback);

        return "redirect:/admin";
    }
}