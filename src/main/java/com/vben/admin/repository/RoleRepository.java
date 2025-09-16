package com.vben.admin.repository;

import com.vben.admin.entity.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
    
    @Query("SELECT r FROM Role r WHERE " +
           "(:name IS NULL OR LOWER(r.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:id IS NULL OR LOWER(r.id) LIKE LOWER(CONCAT('%', :id, '%'))) AND " +
           "(:remark IS NULL OR LOWER(r.remark) LIKE LOWER(CONCAT('%', :remark, '%'))) AND " +
           "(:startTime IS NULL OR r.createTime >= :startTime) AND " +
           "(:endTime IS NULL OR r.createTime <= :endTime) AND " +
           "(:status IS NULL OR r.status = :status)")
    Page<Role> findByFilters(@Param("name") String name,
                            @Param("id") String id,
                            @Param("remark") String remark,
                            @Param("startTime") LocalDateTime startTime,
                            @Param("endTime") LocalDateTime endTime,
                            @Param("status") Integer status,
                            Pageable pageable);
}
