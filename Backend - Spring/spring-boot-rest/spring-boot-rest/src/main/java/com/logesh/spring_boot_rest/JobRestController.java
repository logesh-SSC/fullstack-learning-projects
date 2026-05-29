package com.logesh.spring_boot_rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import com.logesh.spring_boot_rest.model.JobPost;
import com.logesh.spring_boot_rest.service.JobService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {
    
    @Autowired
    private JobService jobService;

    // @GetMapping(path="jobPosts",produces = "application/json")
    @GetMapping("jobPosts")
    public List<JobPost> getAllJobPosts() {
        System.out.println("Inside Job Rest Controller - Getting All Job Posts");
        return jobService.getAllJobPosts();
    }

    @GetMapping("jobPost/{postId}")
    public JobPost getJobPost(@PathVariable("postId") int postId){
        System.out.println("Inside Job Rest Controller - Getting Job Post with ID: " + postId);
        return jobService.getJobPost(postId);
    }

    // @PostMapping(path="jobPost",consumes = "application/json")
    @PostMapping("jobPost")
    public void addJobPost(@RequestBody JobPost jobPost){
        System.out.println("Inside Job Rest Controller - Add Job Post: " + jobPost.getPostId());
        jobService.addJobPost(jobPost);
    }

    @PutMapping("jobPost")
    public JobPost updateJobPost(@RequestBody JobPost jobPost){
        System.out.println("Inside Job Rest Controller - Update Job Post: " + jobPost.getPostId());
        jobService.updateJobPost(jobPost);
        return jobService.getJobPost(jobPost.getPostId());
    }   

    @DeleteMapping("jobPost/{postId}")
    public String deleteJobPost(@PathVariable("postId") int postId){
        System.out.println("Inside Job Rest Controller - Delete Job Post with ID: " + postId);
        jobService.deleteJobPost(postId);
        return "Job Post with ID: " + postId + " has been deleted successfully.";
    }

    @GetMapping("jobPosts/search/{keyword}")
    public List<JobPost> returnAllJobPostsByKeyword(@PathVariable("keyword") String keyword) {
        System.out.println("Inside Job Rest Controller - Getting All Job Posts with Keyword: " + keyword);
        // return jobService.getAllJobPosts().stream()
        //         .filter(job -> job.getPostProfile().toLowerCase().contains(keyword.toLowerCase()) ||
        //                 job.getPostDesc().toLowerCase().contains(keyword.toLowerCase()) ||
        //                 job.getPostTechStack().stream().anyMatch(tech -> tech.toLowerCase().contains(keyword.toLowerCase())))
        //         .toList();

        return jobService.getAllJobPostsByKeyWord(keyword);
    }

    @GetMapping("load")
    public String loadData() {
        System.out.println("Inside Job Rest Controller - Load Data");
        jobService.addJobPost(new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,   List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")));
        jobService.addJobPost(new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3, List.of("HTML", "CSS", "JavaScript", "React")));
        jobService.addJobPost(new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4, List.of("Python", "Machine Learning", "Data Analysis")));
        jobService.addJobPost(new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5, List.of("Networking", "Cisco", "Routing", "Switching")));
        jobService.addJobPost(new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3, List.of("iOS Development", "Android Development", "Mobile App")));
        return "Data loaded successfully.";
    }
}
