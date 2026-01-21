package com.github.lucamagio.verxia.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.github.lucamagio.verxia.Model.Users;
import com.github.lucamagio.verxia.Repository.UsersRepository;

@Service
public class UsersService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public UsersService(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Users registerNewUser(Users user) {
        // validazioni (es. username/email unici) qui
        if (usersRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username già esistente");
        }
        // codifica la password PRIMA di salvare
        String passCod = user.getPassword();
        user.setPassword(passwordEncoder.encode(passCod));
        return usersRepository.save(user);
    }

    public Users userLoggato(){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Users user = usersRepository.findByUsername(username).get();

        return user;
    }
}