package com.authorhistory;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthorHistoryController {

    private final AuthorHistoryService service;

    public AuthorHistoryController(AuthorHistoryService service) {
        this.service = service;
    }

    @GetMapping("/authorHistory")
    public List<String> getAuthorHistory(@RequestParam String authorName) {
        if (authorName == null || authorName.isBlank()) {
            throw new IllegalArgumentException("authorName must not be blank");
        }

        return service.getAuthorHistory(authorName);
    }
}