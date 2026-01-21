package com.github.lucamagio.verxia.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.github.lucamagio.verxia.Model.Sentences;

public interface SentencesRepository extends JpaRepository<Sentences, Long> {

    @Query(value = "SELECT * FROM sentences ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Sentences findRandomSentence();

}
