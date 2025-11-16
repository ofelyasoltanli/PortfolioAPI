package org.example.portfolioapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password;

    @Column(unique = true)
    private String email;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Portfolio> portfolios;

    // === REQUIRED METHODS FOR SPRING SECURITY ===

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(); // hələlik rol yoxdursa boş siyahı qaytar
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // hesab vaxtı keçməyib
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // hesab bloklanmayıb
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // şifrə vaxtı keçməyib
    }

    @Override
    public boolean isEnabled() {
        return true; // user aktivdir
    }
}

