package com.learn.firstapp.repository;

import com.learn.firstapp.domain.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface TaskRepo extends JpaRepository<Task, UUID> {
}
