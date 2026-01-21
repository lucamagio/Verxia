package com.github.lucamagio.verxia.DTO;

public class SentenceRequest {

    private String text;
    private Long genreId;


    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    public Long getGenreId() {
        return genreId;
    }
    public void setGenreId(Long genreId) {
        this.genreId = genreId;
    }
}
