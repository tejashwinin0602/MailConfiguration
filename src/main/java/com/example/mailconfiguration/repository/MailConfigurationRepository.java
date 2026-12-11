package com.example.mailconfiguration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mailconfiguration.entity.MailConfiguration;

@Repository
public interface MailConfigurationRepository extends JpaRepository<MailConfiguration, Long> {

    MailConfiguration findByStatus(Integer status);

}