package com.capstone.ebookstore.security;

import com.capstone.ebookstore.entity.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority
        .SimpleGrantedAuthority;
import org.springframework.security.core.userdetails
        .UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
public class CustomUserPrincipal
        implements UserDetails {

    private final User user;

    public CustomUserPrincipal(
            User user) {

        this.user = user;
    }

    @Override
    public Collection<
            ? extends GrantedAuthority>
    getAuthorities() {

        return List.of(

                new SimpleGrantedAuthority(
                        user.getRole().name()
                )
        );
    }

    @Override
    public String getPassword() {

        return user.getPassword();
    }

    @Override
    public String getUsername() {

        return user.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {

        return true;
    }

    @Override
    public boolean isAccountNonLocked() {

        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {

        return true;
    }

    @Override
    public boolean isEnabled() {

        return true;
    }

    public Long getUserId() {

        return user.getId();
    }
}