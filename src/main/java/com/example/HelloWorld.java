package com.example;

import org.springframework.beans.factory.annotation.Autowired;

public class HelloWorld {
    @Autowired
    private User user;

    public void sayHello() {
        System.out.println("Hello World" + "\nUser: " + user.getName()
                + "\nLast Name: " + user.getLastName()
                + "\nBirthday: " + user.getBirthDay());
    }
}
