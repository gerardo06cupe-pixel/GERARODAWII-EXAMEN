package com.lab.msvcclients.config;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
public class FeignConfig {

    @Value("${msvc.users.urls}")
    private List<String> urls;

    private final AtomicInteger counter = new AtomicInteger(0);

    @Bean
    public RequestInterceptor roundRobinInterceptor() {
        return template -> {
            int index = counter.getAndIncrement() % urls.size();
            String target = urls.get(index);
            template.target(target);
        };
    }
}
