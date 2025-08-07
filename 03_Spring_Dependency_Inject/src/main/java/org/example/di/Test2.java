package org.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Test2 implements DIInterface {
    @Autowired
    DI test1;

    private Test2(){
        System.out.println("Test2 Constructor Called");
    }

//    constructor through dependency inject
//    private Test2(DI test1) {
//        this.test1 = test1;
//    }

//    setter method through dependency inject//    public void setTest1(DI test1) {
//        this.test1 = test1;
//    }

    public void test(){
        test1.sayHello();

    }

//    Interface through dependency inject
    @Override
    public void injected(DI di) {
        this.test1 = di;
    }
}
