package org.example.portfolioapi.controller;

import org.example.portfolioapi.dto.PortfolioDTO;
import org.example.portfolioapi.entity.Portfolio;
import org.example.portfolioapi.entity.User;
import org.example.portfolioapi.repository.UserRepository;
import org.example.portfolioapi.service.PortfolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio")
public class PortfolioController {

    @Autowired
    private PortfolioService portfolioService;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser(UserDetails userDetails) {
        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping
    public Portfolio create(@RequestBody PortfolioDTO dto, @AuthenticationPrincipal UserDetails userDetails) {
        return portfolioService.createPortfolio(getCurrentUser(userDetails), dto);
    }

    @GetMapping
    public Page<Portfolio> getAll(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return portfolioService.getPortfolios(getCurrentUser(userDetails), page, size);
    }

    @GetMapping("/{id}")
    public Portfolio getById(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        return portfolioService.getPortfolioById(getCurrentUser(userDetails), id);
    }

    @PutMapping("/{id}")
    public Portfolio update(
            @PathVariable Long id,
            @RequestBody PortfolioDTO dto,
            @AuthenticationPrincipal UserDetails userDetails) {
        return portfolioService.updatePortfolio(getCurrentUser(userDetails), id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        portfolioService.deletePortfolio(getCurrentUser(userDetails), id);
        return "Deleted successfully";
    }
}


