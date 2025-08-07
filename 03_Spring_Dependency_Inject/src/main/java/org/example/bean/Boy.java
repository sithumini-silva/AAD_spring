package org.example.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Boy {

    @Autowired
            @Qualifier("Girl1")
    Agreement girl;

    public Boy(){
        System.out.println("Boy Constructor Called");
    }

    public void chatWithGirl(){
        girl.chat();
    }
}
