package com.TaskmanagementSystem.Entity;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name="work_flows")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class WorkFlow {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false,unique=true)
	private String workFloName;
	
	@Column(length=5000)
	private String workFlowDescription;
	
	private LocalDateTime createdAt = LocalDateTime.now();
	
	@OneToMany(mappedBy="workflow", cascade=CascadeType.ALL, orphanRemoval=true)
	private List<WorkFlowTransaction>transaction=new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getWorkFloName() {
		return workFloName;
	}

	public void setWorkFloName(String workFloName) {
		this.workFloName = workFloName;
	}

	public String getWorkFlowDescription() {
		return workFlowDescription;
	}

	public void setWorkFlowDescription(String workFlowDescription) {
		this.workFlowDescription = workFlowDescription;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public List<WorkFlowTransaction> getTransaction() {
		return transaction;
	}

	public void setTransaction(List<WorkFlowTransaction> transaction) {
		this.transaction = transaction;
	}

}
