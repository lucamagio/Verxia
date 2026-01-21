package com.github.lucamagio.verxia.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.github.lucamagio.verxia.Model.Genres;
import com.github.lucamagio.verxia.Model.Sentences;
import com.github.lucamagio.verxia.Model.Users;
import com.github.lucamagio.verxia.Repository.SentencesRepository;
import com.github.lucamagio.verxia.Repository.UsersRepository;
import com.github.lucamagio.verxia.Service.UsersService;
import com.github.lucamagio.verxia.Repository.GenresRepository;
import com.github.lucamagio.verxia.DTO.NewUser;
import com.github.lucamagio.verxia.DTO.SentenceRequest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/user/api")
public class RestControllerUsers {

    @Autowired
    private SentencesRepository sentencesRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private GenresRepository genresRepository;

    @Autowired
    private UsersService usersService;
    

    @GetMapping("/genres")
    public List<Genres> getGenres() {
        return genresRepository.findAll();
    }
    

    @PostMapping("/sentences")
    public Sentences createSentence(@RequestBody SentenceRequest req) {
        
        Genres genre = genresRepository.findById(req.getGenreId()).get();
        Sentences sentence = new Sentences();

        sentence.setText(req.getText());
        sentence.setGenre(genre);

        return sentencesRepository.save(sentence);
    }

    @GetMapping("/home")
    public Sentences getSentenceDay() {

        return sentencesRepository.findRandomSentence();
    }  

    @PostMapping("/saveSentence")
    public ResponseEntity<?> saveSentence(@RequestBody Sentences sentenceRequest) {
        
        Users user = usersService.userLoggato();

        Sentences sentence = sentencesRepository.findById(sentenceRequest.getId()).get();

        // controllo se l'ha già salvata
        if (user.getSavedSentences().contains(sentence)) {

            return ResponseEntity.badRequest().body("Hai già salvato questa sentence");
        } 

        user.getSavedSentences().add(sentence);

        usersRepository.save(user);

        return ResponseEntity.ok("Sentence salvata");
    }
    
}
