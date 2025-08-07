package org.example.config;

import org.example.bean.SpringBeanA;
import org.example.bean.SpringBeanB;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
//@ComponentScan(basePackages = "org.example.bean")
public class AppConfig1 {
    @Bean
    public SpringBeanA springBeanA() {
        return new SpringBeanA();
    }

    @Bean
    public SpringBeanB springBeanB() {
        return new SpringBeanB();
    }
}
