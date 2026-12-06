package com.example.Coding_Platform.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "test_cases")
public class TestCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="problem_id",nullable = false)
    private Problem problem;


    @Column(nullable = false,columnDefinition = "TEXT")
    private String input;

    @Column(nullable = false,columnDefinition = "TEXT")
    private String expectedOutput;

    @Column(nullable = false)
    @Builder.Default
    private Boolean hidden=true;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate()
    {
        createdAt=LocalDateTime.now();
    }

}
