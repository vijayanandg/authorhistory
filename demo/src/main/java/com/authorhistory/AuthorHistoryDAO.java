package com.authorhistory;

import java.time.Duration;

@Component
public class AuthorHistoryDAO {

    private RestClient restClient;

    public AuthorHistoryDAO(){
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(5));
        this.restClient = RestClient.builder().baseUrl("https://jsonmock.hackerrank.com/api").requestFactory(factory).build();
    }

    //Retrieve authorUserHistory
    public AuthorResponse getAuthor(String name){
        return callWithRetry(() -> restClient.get()
                .uri("/article_users?username={name}",name)
                .retrieve()
                .body(AuthorResponse.class));
    }

    //Retrieve authorArticleDetailsHistory
    public ArticlesResponse getArticles(String name){
        return callWithRetry(() -> restClient.get()
                .uri("/articles?author={name}&page={page}",name,page)
                .retrieve()
                .body(ArticlesResponse.class));
    }

    private <T> callWithRetry(java.util.fucntion.Supplier<T> call){
        RestClientException lastError = null;
        for (int attempt = 1; attempt<=3;attempt++){
            try{
                return call.get();
        } catch(HttpClientErrorException e){
            throw new ExternalApiException("External API rejected the request:" + e.getStatusCode(),e);
        } catch (RestClientException e){
            lastError =e;
            if (attempt < 3){
                sleep (500*3);
            }

        }
    }
    throw new ExtenralApiException("External API failed after 3 attempts",lastError);
}

private void sleep(long ms){
    try{
        Thread.sleep(ms);
    } catch (InterruptedException e){
        Thread.currentThread().interrup();
    }
}
}
