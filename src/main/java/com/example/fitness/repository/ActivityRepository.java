package com.example.fitness.repository;

import com.example.fitness.entity.ActivityEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<ActivityEntry, String> {}
