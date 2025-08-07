package org.example.config;

import org.example.bean.SpringBeanE;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = "org.example.bean")
@Import({AppConfig1.class, AppConfig2.class})
//@ImportResource()
public class AppConfig {

}
