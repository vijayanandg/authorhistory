package com.authorhistory;

@RestController
public class AuthorHistoryController{

    private final AuthorHistoryService service;

    public AuthorHistoryController(AuthorHistoryService service){
        this.service = service;        
    }

    @GetMapping("/authorHistory")
    public List<String> getAuthorHistory(@RequsetParam String authorName){
        if(authorName.isBlank()){
            throw new IllegalArgumentException("authorName must not be blank");
        }

        return service.getAuthorHistory(authorName);
    }

}