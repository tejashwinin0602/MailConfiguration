package com.example.mailconfiguration.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "mail_configuration")
public class MailConfiguration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "slno")
    private Long slno;

    @Column(name = "email")
    private String email;

    @Column(name = "app_password")
    private String appPassword;

    @Column(name = "status")
    private Integer status;

    public Long getSlno() {
        return slno;
    }

    public void setSlno(Long slno) {
        this.slno = slno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAppPassword() {
        return appPassword;
    }

    public void setAppPassword(String appPassword) {
        this.appPassword = appPassword;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
