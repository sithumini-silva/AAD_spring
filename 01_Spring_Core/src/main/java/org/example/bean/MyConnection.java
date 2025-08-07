package org.example.bean;

import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;

public class MyConnection {
    public MyConnection() {
        System.out.println("MyConnection constructor called");
    }
}
