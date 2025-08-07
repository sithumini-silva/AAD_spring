package org.example.di;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.stereotype.Component;

@Component
public class Test1 implements DI {
    private Test1() {
        System.out.println("Test1 constructor Called");
    }

    @Override
    public void sayHello() {
        System.out.println("Test1() say Hello....");
    }
}
