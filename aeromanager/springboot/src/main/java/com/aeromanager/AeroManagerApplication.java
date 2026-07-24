package com.aeromanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * AeroManager - Aviation Operations and Crew Management System
 *
 * Clean Architecture & Domain-Driven Design (DDD) ile tasarlanmış
 * havacılık operasyon yönetim sistemi.
 */
@SpringBootApplication
public class AeroManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AeroManagerApplication.class, args);
    }
}
