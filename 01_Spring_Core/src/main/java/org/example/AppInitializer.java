package org.example;

import org.example.bean.MyConnection;
import org.example.bean.SpringBean;
import org.example.bean.TestBean1;
import org.example.bean.TestBean2;
import org.example.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppInitializer {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.register(AppConfig.class);
        context.refresh();

//        SpringBean springBean1 = context.getBean(SpringBean.class);
//        System.out.println(springBean1);

//        Runtime.getRuntime().addShutdownHook(new Thread() {
//            @Override
//            public void run() {
//                context.close();
//            }
//        });

        TestBean1 testBean1 = context.getBean(TestBean1.class);
        System.out.println(testBean1);

        TestBean2 testBean2 = context.getBean(TestBean2.class);
        System.out.println(testBean2);
//
//        SpringBean springBean = context.getBean(SpringBean.class);
//        System.out.println(springBean);
//
////        Bean id
//        TestBean1 testBean1 = (TestBean1) context.getBean("testBean1");
//        System.out.println(testBean1);
//
////        Bean class and id
//        TestBean2 testBean2 = (TestBean2) context.getBean("sithu", TestBean2.class);
//        System.out.println(testBean2);

//        MyConnection myConnection = context.getBean(MyConnection.class);
//        System.out.println(myConnection);

//      Bean id --> bean method name
//        MyConnection myConnection1 = (MyConnection) context.getBean("getMyConnection");
//        System.out.println(myConnection1);

//        Bean class and id
//        MyConnection myConnection2 = (MyConnection) context.getBean("getMyConnection", MyConnection.class);
//        System.out.println(myConnection2);

        MyConnection myConnection1 = context.getBean(MyConnection.class);
        System.out.println(myConnection1);

        MyConnection myConnection2 = context.getBean(MyConnection.class);
        System.out.println(myConnection2);

        context.registerShutdownHook();
    }
}