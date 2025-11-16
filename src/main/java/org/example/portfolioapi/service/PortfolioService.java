package org.example.portfolioapi.service;

import org.example.portfolioapi.dto.PortfolioDTO;
import org.example.portfolioapi.entity.Portfolio;
import org.example.portfolioapi.entity.User;
import org.example.portfolioapi.exception.ResourceNotFoundException;
import org.example.portfolioapi.repository.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    // CREATE
    public Portfolio createPortfolio(User user, PortfolioDTO dto) {
        Portfolio portfolio = new Portfolio();
        portfolio.setUser(user);
        portfolio.setProjects(dto.getProjects());
        portfolio.setSkills(dto.getSkills());
        portfolio.setExperience(dto.getExperience());
        portfolio.setEducation(dto.getEducation());
        return portfolioRepository.save(portfolio);
    }

    // GET ALL
    public List<Portfolio> getPortfolios(User user) {
        return portfolioRepository.findByUser(user);
    }

    // GET BY ID
    public Portfolio getPortfolioById(User user, Long id) {
        return portfolioRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Portfolio not found"));
    }

    // UPDATE
    public Portfolio updatePortfolio(User user, Long id, PortfolioDTO dto) {
        Portfolio portfolio = getPortfolioById(user, id);
        portfolio.setProjects(dto.getProjects());
        portfolio.setSkills(dto.getSkills());
        portfolio.setExperience(dto.getExperience());
        portfolio.setEducation(dto.getEducation());
        return portfolioRepository.save(portfolio);
    }

    // DELETE
    public void deletePortfolio(User user, Long id) {
        Portfolio portfolio = getPortfolioById(user, id);
        portfolioRepository.delete(portfolio);
    }
}


