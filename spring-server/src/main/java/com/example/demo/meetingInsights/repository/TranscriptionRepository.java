package com.example.demo.meetingInsights.repository;

import com.example.demo.meetingInsights.entity.Transcription;
import com.example.demo.meetingInsights.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TranscriptionRepository extends JpaRepository<Transcription, UUID> {
    List<Transcription> findByUserOrderByCreatedAtDesc(User user);
}
