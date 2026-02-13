package com.TaskmanagementSystem.DTO;

import java.time.LocalDateTime;

import com.TaskmanagementSystem.Enum.IssuePriority;
import com.TaskmanagementSystem.Enum.IssueStatus;
import com.TaskmanagementSystem.Enum.IssueType;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IssueDTO {
	
	private String issueKey;
	private String issueTitle;
	private String description;
	private IssueType issueType;
	private IssuePriority issuepriority;
	private IssueStatus issueStatus;
	private String AssigneeEmail;
	private String reporterEmail;
	private Long epicId;
	private Long sprintId;
	private LocalDateTime createdAt;
	private LocalDateTime dueDate;
	private LocalDateTime upadateAt;
	
	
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
	public IssueType getIssueType() {
		return issueType;
	}
	public void setIssueType(IssueType issueType) {
		this.issueType = issueType;
	}
	public IssuePriority getIssuepriority() {
		return issuepriority;
	}
	public void setIssuepriority(IssuePriority issuepriority) {
		this.issuepriority = issuepriority;
	}
	public IssueStatus getIssueStatus() {
		return issueStatus;
	}
	public void setIssueStatus(IssueStatus issueStatus) {
		this.issueStatus = issueStatus;
	}
	public String getAssigneeEmail() {
		return AssigneeEmail;
	}
	public void setAssigneeEmail(String assigneeEmail) {
		AssigneeEmail = assigneeEmail;
	}
	public String getReporterEmail() {
		return reporterEmail;
	}
	public void setReporterEmail(String reporterEmail) {
		this.reporterEmail = reporterEmail;
	}
	public Long getEpicId() {
		return epicId;
	}
	public void setEpicId(Long epicId) {
		this.epicId = epicId;
	}
	public Long getSprintId() {
		return sprintId;
	}
	public void setSprintId(Long sprintId) {
		this.sprintId = sprintId;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getDueDate() {
		return dueDate;
	}
	public void setDueDate(LocalDateTime dueDate) {
		this.dueDate = dueDate;
	}
	public LocalDateTime getUpadateAt() {
		return upadateAt;
	}
	public void setUpadateAt(LocalDateTime upadateAt) {
		this.upadateAt = upadateAt;
	}
	
	
	
	

}
