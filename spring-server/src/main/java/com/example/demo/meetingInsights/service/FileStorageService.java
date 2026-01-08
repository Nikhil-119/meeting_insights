package com.example.demo.meetingInsights.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FileStorageService {

    @Value("${app.file.storage.location}")
    private String storageLocation;


}
