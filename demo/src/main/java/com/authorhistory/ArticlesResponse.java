package com.authorhistory;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ArticlesResponse(
        @JsonProperty("total_pages") int totalPages,
        List<Article> data) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Article(
            String title,
            @JsonProperty("story_title") String storyTitle) {
    }
}
