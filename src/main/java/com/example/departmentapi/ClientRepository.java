package com.example.departmentapi;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.departmentapi.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}