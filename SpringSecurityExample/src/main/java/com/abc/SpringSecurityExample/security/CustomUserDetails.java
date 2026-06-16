package com.abc.SpringSecurityExample.security;
import com.abc.SpringSecurityExample.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final User user;



    public CustomUserDetails(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    @Override
    public String getUsername() {
        return user.getUserName();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return user.getRoles()
                   .stream()
                   .map(role -> new SimpleGrantedAuthority(role.getRoleName())).toList();
    }

    @Override public boolean isAccountNonExpired() { return user.getAccountNonExpired(); }
    @Override public boolean isAccountNonLocked() { return user.getAccountNonLocked(); }
    @Override public boolean isCredentialsNonExpired() { return user.getCredentialsNonExpired(); }
    @Override public boolean isEnabled() { return user.getEnabled(); }
}