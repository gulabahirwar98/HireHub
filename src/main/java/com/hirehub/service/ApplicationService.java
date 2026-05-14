package com.hirehub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hirehub.Entity.Application;
import com.hirehub.Repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public Application apply(Application app) {
        app.setStatus("APPLIED");
        return applicationRepository.save(app);
    }
}