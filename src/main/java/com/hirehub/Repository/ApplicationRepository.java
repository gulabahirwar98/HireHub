package com.hirehub.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hirehub.Entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}
