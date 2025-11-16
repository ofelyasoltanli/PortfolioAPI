package org.example.portfolioapi.service;

import org.example.portfolioapi.dto.PortfolioDTO;
import org.example.portfolioapi.entity.Portfolio;
import org.example.portfolioapi.entity.User;
import org.example.portfolioapi.exception.ResourceNotFoundException;
import org.example.portfolioapi.repository.PortfolioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class PortfolioServiceTest {

    @Mock
    private PortfolioRepository portfolioRepository;

    @InjectMocks
    private PortfolioService portfolioService;

    private User user;
    private Portfolio portfolio;
    private PortfolioDTO dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1L);
        user.setUsername("testuser");

        portfolio = new Portfolio();
        portfolio.setId(10L);
        portfolio.setUser(user);
        portfolio.setProjects("Old Projects");
        portfolio.setSkills("Old Skills");
        portfolio.setExperience("Old Experience");
        portfolio.setEducation("Old Education");

        dto = new PortfolioDTO();
        dto.setProjects("New Projects");
        dto.setSkills("New Skills");
        dto.setExperience("New Experience");
        dto.setEducation("New Education");
    }

    @Test
    void testCreatePortfolio() {
        when(portfolioRepository.save(any(Portfolio.class))).thenAnswer(i -> i.getArgument(0));

        Portfolio result = portfolioService.createPortfolio(user, dto);

        assertEquals("New Projects", result.getProjects());
        assertEquals("New Skills", result.getSkills());
        assertEquals(user, result.getUser());

        verify(portfolioRepository, times(1)).save(any(Portfolio.class));
    }

    @Test
    void testGetPortfolios() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Portfolio> page = new PageImpl<>(java.util.List.of(portfolio));

        when(portfolioRepository.findByUser(user, pageable)).thenReturn(page);

        Page<Portfolio> result = portfolioService.getPortfolios(user, 0, 10);

        assertEquals(1, result.getContent().size());
        assertEquals(portfolio.getId(), result.getContent().get(0).getId());
    }

    @Test
    void testGetPortfolioById() {
        when(portfolioRepository.findByIdAndUser(10L, user)).thenReturn(Optional.of(portfolio));

        Portfolio result = portfolioService.getPortfolioById(user, 10L);

        assertNotNull(result);
        assertEquals(10L, result.getId());
    }

    @Test
    void testGetPortfolioById_NotFound() {
        when(portfolioRepository.findByIdAndUser(10L, user)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                portfolioService.getPortfolioById(user, 10L)
        );
    }

    @Test
    void testUpdatePortfolio() {
        when(portfolioRepository.findByIdAndUser(10L, user)).thenReturn(Optional.of(portfolio));
        when(portfolioRepository.save(any(Portfolio.class))).thenAnswer(i -> i.getArgument(0));

        Portfolio updated = portfolioService.updatePortfolio(user, 10L, dto);

        assertEquals("New Projects", updated.getProjects());
        assertEquals("New Skills", updated.getSkills());
        assertEquals("New Experience", updated.getExperience());
    }

    @Test
    void testDeletePortfolio() {
        when(portfolioRepository.findByIdAndUser(10L, user)).thenReturn(Optional.of(portfolio));

        portfolioService.deletePortfolio(user, 10L);

        verify(portfolioRepository, times(1)).delete(portfolio);
    }

    @Test
    void testDeletePortfolio_NotFound() {
        when(portfolioRepository.findByIdAndUser(10L, user)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                portfolioService.deletePortfolio(user, 10L)
        );
    }
}

