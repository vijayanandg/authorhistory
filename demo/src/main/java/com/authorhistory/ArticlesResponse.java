package com.authorhistory;

@JsonIgnoreProperties(ignoreUnknown=true)
    public record ArticlesResponse(
            @JsonProperty("total_pages") int totalPages, 
            List<Article> data) {
            
                @JsonIgnoreProperties(ignoreUnknown=true)
                public record Article(
                String title,
                @JsonProperty("story_title") String storyTitle)
                {}        
        }    
