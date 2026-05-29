package com.logesh.spring_boot_rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.logesh.spring_boot_rest.model.JobPost;
import com.logesh.spring_boot_rest.repo.JobRepo;

@Service
public class JobService {

    @Autowired
    private JobRepo jobRepo;

    public void addJobPost(JobPost jobPost) {
        System.out.println("Inside Job Service - Adding Job Post: " + jobPost.getPostId());
        // jobRepo.addJobPost(jobPost);
        jobRepo.save(jobPost);
    }
    
    public List<JobPost> getAllJobPosts() {
        System.out.println("Inside Job Service - Getting All Job Posts");
        // int x = 10/0; // This will throw an exception to demonstrate AOP logging
        return jobRepo.findAll();
    }

    public JobPost getJobPost( int postId) {
        System.out.println("Inside Job Service - Getting Job Post");
        return jobRepo.findById(postId).orElse(null);
    }

    public void updateJobPost(JobPost jobPost) {
        System.out.println("Inside Job Service - Updating Job Post: " + jobPost.getPostId());
        jobRepo.save(jobPost);
    }

    public void deleteJobPost(int postId) {
        System.out.println("Inside Job Service - Deleting Job Post with ID: " + postId);
        jobRepo.deleteById(postId);
    }

    public List<JobPost> getAllJobPostsByKeyWord(String keyword) {
        System.out.println("Inside Job Service - Getting All Job Posts by Keyword: " + keyword);
        return jobRepo.findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(keyword, keyword);
    }
}