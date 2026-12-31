package com.example.taskflow.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.taskflow.dto.CreateProjectRequest;
import com.example.taskflow.dto.ProjectResponse;
import com.example.taskflow.entity.Project;
import com.example.taskflow.entity.User;
import com.example.taskflow.exception.ResourceNotFoundException;
import com.example.taskflow.repository.ProjectRepository;
import com.example.taskflow.repository.UserRepository;

@Service
public class ProjectService {
	
	private static final String TEMP_OWNER_EMAIL = "owner@test.com";
	private ProjectRepository projectRepo;
	private UserRepository userRepo;
	
	public ProjectService(ProjectRepository projectRepo, UserRepository userRepo) {
		this.projectRepo=projectRepo;
		this.userRepo=userRepo;
	}
	
    @Transactional
    public ProjectResponse create(CreateProjectRequest request) {
        User owner =userRepo.findByEmail(TEMP_OWNER_EMAIL)
                .orElseThrow(() -> new ResourceNotFoundException("Test owner not found"));

        Project project = new Project();
        project.setName(request.name());
        project.setDescription(request.description());
        project.setOwner(owner);
        project.getMembers().add(owner);   // the owner is also a member

        Project saved = projectRepo.save(project);
        return toResponse(saved);
    }
	
	   @Transactional(readOnly = true)
	    public ProjectResponse getById(Long id) {
	        Project project = projectRepo.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + id));
	        return toResponse(project);
	    }

	private ProjectResponse toResponse(Project project) {
		return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getOwner().getId(),
                project.getOwner().getName(),
                project.getCreatedAt());
	}
	

}
