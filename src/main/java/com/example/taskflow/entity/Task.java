package com.example.taskflow.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.taskflow.enums.Priority;
import com.example.taskflow.enums.TaskStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tasks")
public class Task {

	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	private String title;
	
	private String descriptionl;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private TaskStatus status = TaskStatus.TODO;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private Priority priority = Priority.MEDIUM;
	
	private LocalDate dueDate;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id")
    private Project project;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="assignee_id")
	private User assignee;
	
	private LocalDateTime createdAt = LocalDateTime.now();
}
