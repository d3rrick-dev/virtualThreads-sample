package com.example.virtualthreads.service;

import com.example.virtualthreads.models.CombinedResult;
import com.example.virtualthreads.models.Post;
import com.example.virtualthreads.models.User;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class ExternalDataService {

    private final RestClient restClient;

    public ExternalDataService(RestClient restClient) {
        this.restClient = restClient;
    }

    public CombinedResult fetchUserData(int userId) {

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            Future<User> userFuture = executor.submit(() ->
                    restClient.get()
                            .uri("https://jsonplaceholder.typicode.com/users/{id}", userId)
                            .retrieve()
                            .body(User.class)
            );

            Future<List<Post>> postsFuture = executor.submit(() ->
                    restClient.get()
                            .uri("https://jsonplaceholder.typicode.com/posts?userId={id}", userId)
                            .retrieve()
                            .body(new ParameterizedTypeReference<>() {
                            })
            );

            return new CombinedResult(
                    userFuture.get(),
                    postsFuture.get()
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted while fetching user data", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Failed to fetch user data", e.getCause());
        }
    }
}