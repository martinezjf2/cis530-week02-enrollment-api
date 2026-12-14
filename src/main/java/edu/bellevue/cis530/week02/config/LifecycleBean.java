package edu.bellevue.cis530.week02.config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LifecycleBean {

    @PostConstruct
    public void start() {
        System.out.println(
                "LifecycleBean: @PostConstruct called.");
    }

    @PreDestroy
    public void stop() {
        System.out.println(
                "LifecycleBean: @PreDestroy called.");
    }
}