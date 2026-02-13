package com.TaskmanagementSystem.Entity;

import java.time.LocalDateTime;

import com.TaskmanagementSystem.Enum.IssuePriority;
import com.TaskmanagementSystem.Enum.IssueStatus;
import com.TaskmanagementSystem.Enum.IssueType;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name="issue")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Issue {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=true,nullable=false)
	private String issueKey;
	@Column(nullable=false)
	private String issueTitle;
	
	@Column(length=10000)
	private String description;
	
	@Enumerated(EnumType.STRING)
	private IssueType issuetype;
	
	@Enumerated(EnumType.STRING)
	private IssuePriority priority;
	
	@Enumerated(EnumType.STRING)
	private IssueStatus status;
	
	  @Enumerated(EnumType.STRING)
	    private IssueType issueType;   // ✅ ENUM

	
	private String assigneeEmail;
	private String repoterEmail;
	
	private LocalDateTime createdAt=LocalDateTime.now();
	private LocalDateTime update= LocalDateTime.now();
	
	private LocalDateTime dueDate;
	
	private Long sprintId;
	private Long epicId;
	
	private Long sourceIssueId;
	private Integer backLogPosition;
	private Long workFlowId;
	
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getIssueKey() {
		return issueKey;
	}
	public void setIssueKey(String issueKey) {
		this.issueKey = issueKey;
	}
	public String getIssueTitle() {
		return issueTitle;
	}
	public void setIssueTitle(String issueTitle) {
		this.issueTitle = issueTitle;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public IssueType getIssuetype() {
		return issuetype;
	}
	public void setIssuetype(IssueType issuetype) {
		this.issuetype = issuetype;
	}
	public IssuePriority getPriority() {
		return priority;
	}
	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}
	public IssueStatus getStatus() {
		return status;
	}
	public void setStatus(IssueStatus status) {
		this.status = status;
	}
	public String getAssigneeEmail() {
		return assigneeEmail;
	}
	public void setAssigneeEmail(String assigneeEmail) {
		this.assigneeEmail = assigneeEmail;
	}
	public String getRepoterEmail() {
		return repoterEmail;
	}
	public void setRepoterEmail(String repoterEmail) {
		this.repoterEmail = repoterEmail;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdate() {
		return update;
	}
	public void setUpdate(LocalDateTime update) {
		this.update = update;
	}
	public LocalDateTime getDueDate() {
		return dueDate;
	}
	public void setDueDate(LocalDateTime dueDate) {
		this.dueDate = dueDate;
	}
	public Long getSprintId() {
		return sprintId;
	}
	public void setSprintId(Long sprintId) {
		this.sprintId = sprintId;
	}
	public Long getEpicId() {
		return epicId;
	}
	public void setEpicId(Long epicId) {
		this.epicId = epicId;
	}
	
	public Long getsourceIssueId() {
		return sourceIssueId;
	}
	public void setsourceIssueId(Long sourceIssueId) {
		this.sourceIssueId = sourceIssueId;
	}
	
	public Integer getBackLogPosition() {
		return backLogPosition;
	}
	public void setBackLogPosition(Integer BackLogPosition) {
		this.backLogPosition = backLogPosition;
	}
	public Long getSourceIssueId() {
		return sourceIssueId;
	}
	public void setSourceIssueId(Long sourceIssueId) {
		this.sourceIssueId = sourceIssueId;
	}
	public Long getWorkFlowId() {
		return workFlowId;
	}
	public void setWorkFlowId(Long workFlowId) {
		this.workFlowId = workFlowId;
	}
	public IssueType getIssueType() {
		return issueType;
	}
	public void setIssueType(IssueType issueType) {
		this.issueType = issueType;
	}
	
	
	
}
