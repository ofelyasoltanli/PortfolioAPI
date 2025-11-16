package org.example.portfolioapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(
        name="portfolio",
        indexes = {
                @Index(name = "idx_portfolio_title", columnList = "title"),
                @Index(name = "idx_portfolio_category", columnList = "category")
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projects;
    private String skills;
    private String experience;
    private String education;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}
