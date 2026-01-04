package com.jerressy.taskmaster.repository;

import com.jerressy.taskmaster.entity.TaskEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TaskRepository extends JpaRepository<@NonNull TaskEntity, @NonNull Long> {
}
