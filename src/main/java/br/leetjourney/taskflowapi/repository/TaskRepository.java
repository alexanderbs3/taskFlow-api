package br.leetjourney.taskflowapi.repository;

import br.leetjourney.taskflowapi.domain.entity.Task;
import br.leetjourney.taskflowapi.domain.enums.TaskPriority;
import br.leetjourney.taskflowapi.domain.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task,Long> {

    Page<Task> findByProjectId(Long projectId, Pageable pageable);

    Optional<Task> findByIdAndProjectId(Long id, Long projectId);

    boolean existsByIdAndProjectId(Long id, Long projectId);

    Page<Task> findByAssignedToId(Long userId, Pageable pageable);

    @Query("""
            SELECT t FROM Task t
            WHERE t.project.id = :projectId
            AND (:status IS NULL OR t.status = :status)
            AND (:priority IS NULL OR t.priority = :priority)
            AND (:assignedToId IS NULL OR t.assignedTo.id = :assignedToId)
            ORDER BY
                CASE t.priority
                    WHEN 'CRITICAL' THEN 1
                    WHEN 'HIGH'     THEN 2
                    WHEN 'MEDIUM'   THEN 3
                    WHEN 'LOW'      THEN 4
                END ASC,
                t.dueDate ASC NULLS LAST
            """)
    Page<Task> findByProjectIdWithFilters(
            @Param("projectId") Long projectId,
            @Param("status") TaskStatus status,
            @Param("priority") TaskPriority priority,
            @Param("assignedToId") Long assignedToId,
            Pageable pageable
    );

    @Query("""
            SELECT COUNT(t) FROM Task t
            WHERE t.project.id = :projectId
            AND t.status = :status
            """)
    long countByProjectIdAndStatus(
            @Param("projectId") Long projectId,
            @Param("status") TaskStatus status
    );
}
