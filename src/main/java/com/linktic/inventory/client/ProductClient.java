package com.linktic.inventory.client;

import com.linktic.inventory.dto.ProductDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.util.retry.Retry;

import java.time.Duration;

@Service
public class ProductClient {

    private final WebClient webClient;

    @Value("${services.products.url}")
    private String productsBaseUrl;

    @Value("${security.api-key}")
    private String apiKey;

    public ProductClient(WebClient webClient) { this.webClient = webClient; }

    /**
     * Calls the Products microservice to retrieve a product by its ID.
     *
     * @param productId the ID of the product to retrieve
     * @return the ProductDto containing the product data returned by the Products service
     */
    public ProductDto getProductById(Long productId) {
        return webClient.get()
                .uri(productsBaseUrl + "/product/obtain/" + productId)
                .header("X-API-KEY", apiKey)
                .retrieve()
                .bodyToMono(ProductDto.class)
                .retryWhen(
                        Retry.fixedDelay(3, Duration.ofSeconds(1)) // 3 reintentos cada 1s
                                .filter(throwable -> throwable instanceof WebClientRequestException)
                )
                .block(); // OK because Inventory is not reactive
    }
}