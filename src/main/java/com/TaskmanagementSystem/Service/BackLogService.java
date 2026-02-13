package com.TaskmanagementSystem.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskmanagementSystem.Entity.Issue;
import com.TaskmanagementSystem.Entity.Sprint;
import com.TaskmanagementSystem.Enum.IssueType;
import com.TaskmanagementSystem.Enum.SprintState;
import com.TaskmanagementSystem.Repository.IssueRepository;
import com.TaskmanagementSystem.Repository.SprintRepository;

import jakarta.transaction.Transactional;

@Service
public class BackLogService {

    @Autowired
    private IssueRepository issueRepo;

    @Autowired
    private SprintRepository sprintRepo;

    public List<Issue> getBackLog(Long projectId) {
        if (projectId == null) {
            return issueRepo.findByProjectIdAndSprintIdWithOrderByBackLogPosition(null);
        }
        return issueRepo.findByProjectIdAndSprintIdWithOrderByBackLogPosition(projectId);
    }

    @Transactional
    public void recordBackLog(Long projectId, List<Long> orderIssueId) {
        int pos = 0;

        for (Long issueId : orderIssueId) {
            Issue issue = issueRepo.findById(issueId)
                    .orElseThrow(() -> new RuntimeException("Issue not found"));
            issue.setBackLogPosition(pos++);
            issueRepo.save(issue);
        }
    }

    @Transactional
    public Issue addIssueSprint(Long issueId, Long sprintId) {

        Issue issue = issueRepo.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        Sprint sprint = sprintRepo.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));

        SprintState sprintState = sprint.getState();
        if (sprintState != SprintState.PLANNED && sprintState != SprintState.ACTIVE) {
            throw new RuntimeException("can not add issue to sprint in state: " + sprintState);
        }

        issue.setSprintId(sprintId);
        issue.setBackLogPosition(null);
        return issueRepo.save(issue);
    }

    public Map<String, Object> getBackLogHierarchy(Long projectId) {

        List<Issue> backLog = getBackLog(projectId);
        Map<String, Object> epicMap = new LinkedHashMap<>();

        // EPICS
        for (Issue i : backLog) {
            if (i.getIssuetype() == IssueType.EPICS) {

                Map<String, Object> data = new LinkedHashMap<>();
                data.put("epic", i);
                data.put("stories", new ArrayList<Issue>());
                data.put("subtasks", new HashMap<Long, List<Issue>>());

                epicMap.put(i.getId().toString(), data);
            }
        }

        // STORIES
        for (Issue i : backLog) {
            if (i.getIssuetype() == IssueType.STORIES && i.getEpicId() != null) {

                Map<String, Object> epicData =
                        (Map<String, Object>) epicMap.get(i.getEpicId().toString());

                if (epicData != null) {
                    List<Issue> stories =
                            (List<Issue>) epicData.get("stories");
                    stories.add(i);
                }
            }
        }

        // SUBTASKS  ✅ FIX HERE
        for (Issue i : backLog) {
            if (i.getIssuetype() == IssueType.SUBTASKS && i.getsourceIssueId() != null) {

                Long sourceIssueId = i.getsourceIssueId();

                for (Object obj : epicMap.values()) {

                    Map<String, Object> epicData =
                            (Map<String, Object>) obj;

                    List<Issue> stories =
                            (List<Issue>) epicData.get("stories");

                    Map<Long, List<Issue>> subTasksMap =
                            (Map<Long, List<Issue>>) epicData.get("subtasks");

                    for (Issue story : stories) {
                        if (story.getId().equals(sourceIssueId)) {
                            subTasksMap
                                    .computeIfAbsent(sourceIssueId, k -> new ArrayList<>())
                                    .add(i);
                            break;
                        }
                    }
                }
            }
        }

        return epicMap;
    }
}
