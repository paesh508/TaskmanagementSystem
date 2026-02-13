package com.TaskmanagementSystem.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementSystem.Entity.WorkFlow;
import com.TaskmanagementSystem.Entity.WorkFlowTransaction;

@Repository
public interface WorkFlowTransactionRepository extends JpaRepository<WorkFlowTransaction,Long>{
		
		List<WorkFlowTransaction>findByworkflowId(Long workflowId);
		List<WorkFlowTransaction>findByworkflowId(Long workflowId,String fromStatus);
		List<WorkFlowTransaction> findByWorkflowIdAndFromStatus(
	            Long workflowId,
	            String fromStatus
	    );
		

	
}
