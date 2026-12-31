package com.example.taskflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskflow.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long>{

}
