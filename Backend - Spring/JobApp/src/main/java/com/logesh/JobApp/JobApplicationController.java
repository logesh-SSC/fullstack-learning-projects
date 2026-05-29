package com.logesh.JobApp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.logesh.JobApp.model.JobPost;
import com.logesh.JobApp.service.JobService;


@Controller
public class JobApplicationController {

    @Autowired
    private JobService jobService;

    @GetMapping({"/","/home"})
	public String home() {
        System.out.println("Inside Job Controller - Calling Home Method");
		return "home";
	}
    
    @GetMapping("/addjob")
	public String addjob() {
        System.out.println("Inside Job Controller - Calling AddJob Method");
		return "addjob";
	}

    @PostMapping("/handleForm")
    public String handleForm(JobPost jobPost) {
        System.out.println("Inside Job Controller - Calling Success Method");
        jobService.addJobPost(jobPost);
        return "success";
    }
    
    @GetMapping("/viewalljobs")
	public String viewalljobs(Model model) {
        System.out.println("Inside Job Controller - Calling ViewAllJobs Method");

        List<JobPost> allJobs = jobService.getAllJobPosts();
        model.addAttribute("jobPosts", allJobs);

		return "viewalljobs";
	}
    
}
