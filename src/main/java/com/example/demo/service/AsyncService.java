package com.example.demo.service;

import com.example.demo.model.Country;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.text.MessageFormat;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class AsyncService {

    RestTemplate restTemplate = new RestTemplate();

    @Value("${restCountries.uri}")
    String restCountriesUri;

    @Async
    public CompletableFuture<List<Country>> getCountriesByLang(String lang){
        String url = MessageFormat.format(restCountriesUri, "lang", lang);
        Country[] response = restTemplate.getForObject(url, Country[].class);
        return CompletableFuture.completedFuture(Arrays.asList(response));
    }

    @Async
    public CompletableFuture<List<Country>> getCountriesByRegion(String region){
        String url = MessageFormat.format(restCountriesUri, "region", region);
        Country[] response = restTemplate.getForObject(url, Country[].class);
        return CompletableFuture.completedFuture(Arrays.asList(response));
    }
}
