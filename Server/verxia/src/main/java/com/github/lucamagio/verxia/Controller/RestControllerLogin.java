package com.github.lucamagio.verxia.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.lucamagio.verxia.DTO.NewUser;
import com.github.lucamagio.verxia.Model.Users;
import com.github.lucamagio.verxia.Service.UsersService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class RestControllerLogin {

    @Autowired
    private UsersService usersService;

    @GetMapping("/login")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }

    @PostMapping("/signUp")
    public ResponseEntity<Users> newUser(@RequestBody NewUser newUser) {
        
        Users user = new Users();

        user.setUsername(newUser.getUsername());
        user.setPassword(newUser.getPassword());
        user.setEmail(newUser.getEmail());

        Users userSaved = usersService.registerNewUser(user);
        
        return ResponseEntity.ok(userSaved);
    }
    
    
}
