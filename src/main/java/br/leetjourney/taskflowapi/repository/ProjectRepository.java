package br.leetjourney.taskflowapi.repository;

import br.leetjourney.taskflowapi.domain.entity.Project;
import br.leetjourney.taskflowapi.domain.enums.ProjectStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project,Long> {

    Page<Project> findByOwnerId(Long ownerId, Pageable pageable);

    boolean existsByIdAndOwnerId(Long id, Long ownerId);

    Optional<Project> findByIdAndOwnerId(Long id, Long ownerId);

    @Query("""
            SELECT p FROM Project p
            WHERE p.owner.id = :ownerId
            AND (:status IS NULL OR p.status = :status)
            ORDER BY p.createdAt DESC
            """)
    Page<Project> findByOwnerIdAndOptionalStatus(
            @Param("ownerId") Long ownerId,
            @Param("status") ProjectStatus status,
            Pageable pageable
    );

}
