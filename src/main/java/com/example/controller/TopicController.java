package com.example.controller;

import com.example.entity.Topic;
import com.example.service.TopicService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/topics")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    // Display all topics
    @GetMapping
    public String getAllTopics(Model model) {

        model.addAttribute(
                "topics",
                topicService.getAllTopics()
        );

        return "topic/topic-list";
    }

    // Display topics of a particular module
    @GetMapping("/module/{moduleId}")
    public String getTopicsByModule(
            @PathVariable Long moduleId,
            Model model) {

        model.addAttribute(
                "topics",
                topicService.getTopicsByModule(moduleId)
        );

        model.addAttribute("moduleId", moduleId);

        return "topic/topic-list";
    }

    // Show create topic form
    @GetMapping("/module/{moduleId}/new")
    public String showCreateTopicForm(
            @PathVariable Long moduleId,
            Model model) {

        model.addAttribute("topic", new Topic());
        model.addAttribute("moduleId", moduleId);

        return "topic/topic-form";
    }

    // Create topic
    @PostMapping("/module/{moduleId}")
    public String createTopic(
            @PathVariable Long moduleId,
            @ModelAttribute("topic") Topic topic,
            Model model) {

        try {

            topicService.createTopic(moduleId, topic);

            return "redirect:/topics/module/" + moduleId;

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("moduleId", moduleId);

            return "topic/topic-form";
        }
    }

    // View topic details
    @GetMapping("/{id}")
    public String getTopicById(
            @PathVariable Long id,
            Model model) {

        Topic topic = topicService.getTopicById(id);

        model.addAttribute("topic", topic);

        return "topic/topic-details";
    }

    // Show edit topic form
    @GetMapping("/{id}/edit")
    public String showEditTopicForm(
            @PathVariable Long id,
            Model model) {

        Topic topic = topicService.getTopicById(id);

        model.addAttribute("topic", topic);

        return "topic/topic-form";
    }

    // Update topic
    @PostMapping("/{id}/update")
    public String updateTopic(
            @PathVariable Long id,
            @ModelAttribute("topic") Topic topic,
            Model model) {

        try {

            Topic existingTopic =
                    topicService.getTopicById(id);

            topicService.updateTopic(id, topic);

            return "redirect:/topics/module/"
                    + existingTopic.getCourseModule().getId();

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "topic/topic-form";
        }
    }

    // Delete topic
    @GetMapping("/{id}/delete")
    public String deleteTopic(
            @PathVariable Long id) {

        Topic topic = topicService.getTopicById(id);

        Long moduleId =
                topic.getCourseModule().getId();

        topicService.deleteTopic(id);

        return "redirect:/topics/module/" + moduleId;
    }
}