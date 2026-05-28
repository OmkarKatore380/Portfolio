package com.example.Portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Portfolio.model.ContactInfo;

public interface ContactInfoRepository extends JpaRepository<ContactInfo , Long> {

    
}
