package com.example.demo.controller;

import com.example.demo.model.Country;
import com.example.demo.service.AsyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

//https://fintech.theodo.com/blog-posts/how-to-make-parallel-calls-in-java-spring-boot-application-and-how-to-test-them

@RestController
@RequestMapping("/api/async")
public class AsyncController {

    @Autowired
    AsyncService asyncService;

    @GetMapping(version = "1", value = "/region")
    public ResponseEntity<List<String>> getCountriesByReqionAndLang(@RequestParam String region, @RequestParam String lang){
        List<String> response = null;
        CompletableFuture<List<Country>> countriesByLang = asyncService.getCountriesByLang(lang);
        CompletableFuture<List<Country>> countriedByRegion = asyncService.getCountriesByRegion(region);
        try {
            response = countriesByLang.get().stream().map(Country::getName).collect(Collectors.toList());
            response.retainAll(countriedByRegion.get().stream().map(Country::getName).collect(Collectors.toList()));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.ok(response);
    }

}
