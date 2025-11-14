package com.exmple.hospital;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootApplication
public class HospitalApplication {

    @Autowired
    private DataSource dataSource;

    public static void main(String[] args) {
        SpringApplication.run(HospitalApplication.class, args);
        System.out.println("Tushar Sutar — Hospital Management Backend Started Successfully!");
    }


    @PostConstruct
    public void verifyDatabaseConnection() {
        try (Connection connection = dataSource.getConnection()) {
            if (connection.isValid(5)) {
                System.out.println("PostgreSQL Database Connected Successfully!");
            } else {
                System.out.println("Failed to Connect to Database!");
            }
        } catch (Exception e) {
            System.out.println("Database Connection Error: " + e.getMessage());
        }
    }
}

