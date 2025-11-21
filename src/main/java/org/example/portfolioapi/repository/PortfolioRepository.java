package org.example.portfolioapi.repository;

import org.example.portfolioapi.entity.Portfolio;
import org.example.portfolioapi.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    Page<Portfolio> findByUser(User user, Pageable pageable);

    Optional<Portfolio> findByIdAndUser(Long id, User user);
}
