package com.logesh.spring_data_rest_demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.logesh.spring_data_rest_demo.model.JobPost;

@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

	List<JobPost> findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(String keyword1, String keyword2);

	/*List<JobPost> jobs = new ArrayList<>();

	public JobRepo() {

		// Java Developer Job Post
		jobs.add(new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
				List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")));

		// Frontend Developer Job Post
		jobs.add(
				new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React",
						3, List.of("HTML", "CSS", "JavaScript", "React")));

		// Data Scientist Job Post
		jobs.add(new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
				List.of("Python", "Machine Learning", "Data Analysis")));

		// Network Engineer Job Post
		jobs.add(new JobPost(4, "Network Engineer",
				"Design and implement computer networks for efficient data communication", 5,
				List.of("Networking", "Cisco", "Routing", "Switching")));

		// Mobile App Developer Job Post
		jobs
				.add(new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android",
						3, List.of("iOS Development", "Android Development", "Mobile App")));

	}
	public List<JobPost> returnAllJobPosts() {
		return jobs;
	}

	public void addJobPost(JobPost job) {
        System.out.println("Before Job Repo - Job Post: " + jobs);
		jobs.add(job);
        System.out.println("Inside Job Repo - Added Job Post: " + jobs);

	}
	public JobPost returnJobPost(int postId) {

		System.out.println("Inside Job Repo - Getting Job Post with ID: " + postId);
		// return jobs.stream().filter(job -> job.getPostId() == postId).findFirst().orElse(null);

		for(JobPost job : jobs) {
			if(job.getPostId() == postId) {
				System.out.println("Inside Job Repo - Getting Job Post with ID: " + job);
				return job;
			}
		}
		
		return null;
	}
    public void updateJobPost(JobPost jobPost) {
		System.out.println("Inside Job Repo - Updating Job Post: " + jobPost.getPostId());
		/*for (int i = 0; i < jobs.size(); i++) {
			if (jobs.get(i).getPostId() == jobPost.getPostId()) {
				jobs.set(i, jobPost);
				System.out.println("Inside Job Repo - Updated Job Post: " + jobPost);
				return;
			}
		}
		for(JobPost job : jobs) {
			if(job.getPostId() == jobPost.getPostId()) {
				/* jobs.remove(job);
				 jobs.add(jobPost); 
				job.setPostProfile(jobPost.getPostProfile());
				job.setPostDesc(jobPost.getPostDesc());
				job.setReqExperience(jobPost.getReqExperience());
				job.setPostTechStack(jobPost.getPostTechStack());
				System.out.println("Inside Job Repo - Updated Job Post: " + jobPost);
				return;
			}
		}
		System.out.println("Inside Job Repo - Job Post not found for update: " + jobPost.getPostId());
    }
	public void deleteJobPost(int postId) {
		System.out.println("Inside Job Repo - Deleting Job Post with ID: " + postId);
		// jobs.removeIf(job -> job.getPostId() == postId);

		for (int i = 0; i < jobs.size(); i++) {
			if (jobs.get(i).getPostId() == postId) {
				jobs.remove(i);
				System.out.println("Inside Job Repo - Deleted Job Post with ID: " + postId);
				return;
			}
		}
		System.out.println("Inside Job Repo - Deleted Job Post with ID: " + postId);
	}*/
	
}