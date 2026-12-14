package edu.bellevue.cis530.week02.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanDemoConfig {

    @Bean
    public CommandLineRunner demonstratePrototypeScope(
            ApplicationContext context) {

        return args -> {

            ApiInfoBean bean1 =
                    context.getBean(ApiInfoBean.class);

            ApiInfoBean bean2 =
                    context.getBean(ApiInfoBean.class);

            System.out.println(
                    "Bean 1 ID: " +
                            System.identityHashCode(bean1));

            System.out.println(
                    "Bean 2 ID: " +
                            System.identityHashCode(bean2));

            System.out.println(
                    "Same bean? " +
                            (bean1 == bean2));
        };
    }
}