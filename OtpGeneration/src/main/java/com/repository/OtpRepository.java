package com.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.OtpEntity;
@Repository
public interface OtpRepository extends JpaRepository<OtpEntity, Long> {

    Optional<OtpEntity> findTopByPhoneOrderByCreatedAtDesc(String phone);

    List<OtpEntity> findByPhoneAndCreatedAtAfter(String phone, LocalDateTime time);

  
}