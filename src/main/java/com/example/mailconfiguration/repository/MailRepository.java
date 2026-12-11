
package com.example.mailconfiguration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mailconfiguration.entity.Mail;

@Repository
public interface MailRepository extends JpaRepository<Mail, Long> {

}