package com.rahul.JobApp1.controller;

import java.util.List;
import org.springframework.ui.Model;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.rahul.JobApp1.model.JobPost;
import com.rahul.JobApp1.service.JobService;

@Controller
public class JobController {
	
	
	@Autowired
	private JobService service;
	
	@GetMapping({"/","home"})
	public String home() {
		return "home";
	}
	
	@GetMapping("addjob")
	public String addjob() {
		return "addjob";
	}
	
	@PostMapping("handleForm")
	public String handleForm(JobPost jobPost) {
		service.addJob(jobPost);
		return "success";
	}
	
	@GetMapping("viewalljobs")
	public String getJobs(Model m) {
		List<JobPost> jobs=service.getAllJobs();
		m.addAttribute("jobPosts",jobs);
		return "viewalljobs";
	}
	
}
