package com.logesh.JobApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.logesh.JobApp.model.JobPost;
import com.logesh.JobApp.repo.JobRepo;

@Service
public class JobService {

    @Autowired
    private JobRepo jobRepo;

    public void addJobPost(JobPost jobPost) {
        System.out.println("Inside Job Service - Adding Job Post: " + jobPost.getPostId());
        jobRepo.addJobPost(jobPost);
    }
    
    public List<JobPost> getAllJobPosts() {
        System.out.println("Inside Job Service - Getting All Job Posts");
        return jobRepo.returnAllJobPosts();
    }
}