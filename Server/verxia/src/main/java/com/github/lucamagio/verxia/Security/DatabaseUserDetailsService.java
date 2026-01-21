package com.github.lucamagio.verxia.Security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.github.lucamagio.verxia.Model.Users;
import com.github.lucamagio.verxia.Repository.UsersRepository;

public class DatabaseUserDetailsService implements UserDetailsService {

    @Autowired
    public UsersRepository usersRepository;

    public DatabaseUserDetailsService(){

    }

    public DatabaseUserDetailsService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        Optional<Users> optUser = usersRepository.findByUsername(username);

        if (optUser.isPresent()) {
            return new DatabaseUserDetails(optUser.get());
        } else{
            throw new UsernameNotFoundException("Username non trovato");
        }
    }   
}
