package com.example.infra.client;

import com.example.domain.BusinessException;
import com.example.domain.NotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Component
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(@Value("${catalog.url}") String catalogUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(catalogUrl)
                .build();
    }

    public void decrementStock(Long bookId) {
        try {
            restClient.post()
                    .uri("/internal/books/{bookId}/decrement-stock", bookId)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound ex) {
            throw new NotFoundException("Livre introuvable");
        } catch (HttpClientErrorException.BadRequest ex) {
            throw new BusinessException("Livre indisponible");
        }
    }

    public void incrementStock(Long bookId) {
        try {
            restClient.post()
                    .uri("/internal/books/{bookId}/increment-stock", bookId)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound ex) {
            throw new NotFoundException("Livre introuvable");
        }
    }
}