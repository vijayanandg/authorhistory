package com.authorhistory;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthorResponse(List<Author> data) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Author(String about) {
    }
}
