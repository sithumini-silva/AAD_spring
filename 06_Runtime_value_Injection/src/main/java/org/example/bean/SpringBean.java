package org.example.bean;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class SpringBean implements InitializingBean {

    @Value("sithu")
    private String name;

    public SpringBean() {
        System.out.println(name);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println(name);
    }


//    @Autowired(required = false)
//    public SpringBean(@Value("sithu-silva")  String name,@Value("1") int id,@Value("true") boolean value) {
//        System.out.println("Name: " + name);
//        System.out.println("Id: " + id);
//        System.out.println("Value: " + value);
//    }
//
//    @Autowired(required = false)
//    public SpringBean(@Value("sithu-silva")  String name,@Value("1") int id) {
//        System.out.println("Name: " + name);
//        System.out.println("Id: " + id);
//    }
}
