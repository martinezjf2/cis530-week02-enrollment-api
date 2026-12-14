package edu.bellevue.cis530.week02.config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class ApiInfoBean {

    @PostConstruct
    public void init() {
        System.out.println("ApiInfoBean created.");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("ApiInfoBean destroyed.");
    }
}