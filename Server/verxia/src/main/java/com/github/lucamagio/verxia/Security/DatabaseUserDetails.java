package com.github.lucamagio.verxia.Security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.github.lucamagio.verxia.Model.Roles;
import com.github.lucamagio.verxia.Model.Users;

public class DatabaseUserDetails implements UserDetails{

    private final Long id;
    private final String email;
    private final String password;
    private final String username;
    private final List<GrantedAuthority> authorities;

    public DatabaseUserDetails(Users user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.username = user.getUsername();
        this.authorities = new ArrayList<>();

        Roles ruolo = user.getRole();
        if (ruolo != null) {
            this.authorities.add(new SimpleGrantedAuthority(ruolo.getName()));
        }
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public List<GrantedAuthority> getAuthorities() {
        return authorities;
    }
}
