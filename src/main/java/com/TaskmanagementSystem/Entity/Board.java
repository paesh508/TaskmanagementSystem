package com.TaskmanagementSystem.Entity;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.TaskmanagementSystem.Enum.BoardType;

import jakarta.persistence.*;

@Entity
@Table(name="boards")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Board {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private String projectKey;
	
	@Enumerated(EnumType.STRING)
	private BoardType boardType;
	
	private LocalDateTime createdAt= LocalDateTime.now();
	
	
	
	@OneToMany(mappedBy = "board",cascade=CascadeType.ALL,orphanRemoval=true)
	@OrderBy("position")
	private List<BoardColumn>column = new ArrayList<>();
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getProjectKey() {
		return projectKey;
	}

	public void setProjectKey(String projectKey) {
		this.projectKey = projectKey;
	}

	public BoardType getBoardType() {
		return boardType;
	}

	public void setBoardType(BoardType boardType) {
		this.boardType = boardType;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	
	
	
	

}
