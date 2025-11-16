package org.example.portfolioapi.service;

import org.example.portfolioapi.dto.PortfolioDTO;
import org.example.portfolioapi.entity.Portfolio;
import org.example.portfolioapi.entity.User;
import org.example.portfolioapi.exception.ResourceNotFoundException;
import org.example.portfolioapi.repository.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    public Portfolio createPortfolio(User user, PortfolioDTO dto) {
        Portfolio portfolio = new Portfolio();
        portfolio.setUser(user);
        portfolio.setProjects(dto.getProjects());
        portfolio.setSkills(dto.getSkills());
        portfolio.setExperience(dto.getExperience());
        portfolio.setEducation(dto.getEducation());
        return portfolioRepository.save(portfolio);
    }

    public Page<Portfolio> getPortfolios(User user, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return portfolioRepository.findByUser(user, pageable);
    }

    public Portfolio getPortfolioById(User user, Long id) {
        return portfolioRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Portfolio not found"));
    }

    public Portfolio updatePortfolio(User user, Long id, PortfolioDTO dto) {
        Portfolio portfolio = getPortfolioById(user, id);
        portfolio.setProjects(dto.getProjects());
        portfolio.setSkills(dto.getSkills());
        portfolio.setExperience(dto.getExperience());
        portfolio.setEducation(dto.getEducation());
        return portfolioRepository.save(portfolio);
    }

    public void deletePortfolio(User user, Long id) {
        Portfolio portfolio = getPortfolioById(user, id);
        portfolioRepository.delete(portfolio);
    }
}


