package com.TaskmanagementSystem.Entity;

import java.time.LocalDateTime;
import java.util.Set;

import com.TaskmanagementSystem.Enum.NotificationEvent;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="notification_scheme")
public class NotificationScheme {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private Set<String> recipientEmail;
	private String subject;
	
	@Column(columnDefinition="TEXT",length=10000)
	private String body;
	
	private NotificationEvent event;
	private Long entityId;
	private LocalDateTime createdAt =LocalDateTime.now();
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Set<String> getRecipientEmail() {
		return recipientEmail;
	}
	public void setRecipientEmail(Set<String> recipientEmail) {
		this.recipientEmail = recipientEmail;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public NotificationEvent getEvent() {
		return event;
	}
	public void setEvent(NotificationEvent event) {
		this.event = event;
	}
	public Long getEntityId() {
		return entityId;
	}
	public void setEntityId(Long entityId) {
		this.entityId = entityId;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	

}
