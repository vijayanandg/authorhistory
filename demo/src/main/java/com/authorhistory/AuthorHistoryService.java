package com.authorhistory;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.authorhistory.AuthorHistoryDAO;

@Service
public class AuthorHistoryService {

    private final AuthorHistoryDAO dao;

    public AuthorHistoryService(AuthorHistoryDAO dao){
        this.dao= dao;
    }
    
    public List<String> getAuthorHistory(String authorName){
        List<String> history = new ArrayList<>();

        //1. Get Author info -- "about"
        AuthorResponse author = dao.getAuthor(authorName);
        if(author!=null && author.data()!=null && !author.data().isEmpty()){
            String about = author.data().get(0).about();
            if (about!=null && !about.isEmpty()){
                history.add(about);
            }
        }

        int page =1;
        int totalPages = 1;
        while (page<=totalPages){
            ArticlesResponse articles = dao.getArticles(authorName,page);
            if (articles == null || articles.data() ==  null){
                break;
            }
            totalPages = articles.totalPages();
            for (ArticlesResponse.Article article:articles.data()){
                String title = article.title();
                String storyTitle = article.storyTitle();
                if (title!=null&&!title.isEmpty()){
                    history.add(title);
                }else if (storyTitle!=null&&!storyTitle.isEmpty()){
                    history.add(storyTitle);
                }

            }
            page++;
        }
         return history;   
        }
    }
