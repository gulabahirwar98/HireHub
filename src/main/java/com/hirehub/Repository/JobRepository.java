package com.hirehub.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hirehub.Entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
}