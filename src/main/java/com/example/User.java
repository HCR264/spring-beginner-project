package com.example;

import org.springframework.beans.factory.annotation.Value;
import java.util.Date;

public class User {
    @Value("Harold")
    private String name;
    @Value("Cruz-Ramirez")
    private String lastName;
    @Value("10/12/2001")
    private Date birthDay;

    //Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setBirthDay(Date birthDay) {
        this.birthDay = birthDay;
    }

    //Getters
    public String getName() {
        return name;
    }
    public String getLastName() {
        return lastName;
    }
    public Date getBirthDay() {
        return birthDay;
    }
}
