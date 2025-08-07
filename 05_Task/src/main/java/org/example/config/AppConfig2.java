package org.example.config;

import org.example.bean.SpringBeanB;
import org.example.bean.SpringBeanC;
import org.example.bean.SpringBeanD;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig2 {
    @Bean
    public SpringBeanC springBeanC() {
        return new SpringBeanC();
    }

    @Bean
    public SpringBeanD springBeanD() {
        return new SpringBeanD();
    }
}
