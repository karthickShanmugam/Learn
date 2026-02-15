package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        int a =10;
        int b=30;
        int c = a+b;
        System.out.println("answer0"+c);
        return "Hello WebLogic 🚀 Working!";
    }

}