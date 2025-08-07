package org.example.bean;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class MyConnection implements DisposableBean, BeanNameAware, BeanFactoryAware, ApplicationContextAware, InitializingBean {
//    state of instantiation
    public MyConnection() {
        System.out.println("MyConnection constructor");
    }

//    bean name aware
    @Override
    public void setBeanName(String name) {
        System.out.println("setBeanName name");
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        System.out.println("setBeanFactory is called");
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("setApplicationContext is called");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("afterPropertiesSet is called");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("MyConnection destroy");
    }



}
