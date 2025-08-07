package org.example.bean;

import org.springframework.stereotype.Component;

@Component
public class SpringBean {
    public SpringBean() {
        System.out.println("SpringBean Constructor called");
    }
    public void test(){
        System.out.println("test");
    }
}
