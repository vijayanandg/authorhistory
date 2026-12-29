package com.authorhistory;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthorResponse (List<Author> data) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Author (String about) {        
    }
    
}
