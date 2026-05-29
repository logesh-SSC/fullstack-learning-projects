package com.logesh.quizapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logesh.quizapp.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
