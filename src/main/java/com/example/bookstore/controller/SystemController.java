package com.example.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/system")
public class SystemController {

    @Autowired
    private ApplicationContext context;

    @GetMapping("/beans")
    public String[] getAllBeans() {
        return context.getBeanDefinitionNames();
    }

    @GetMapping("/bean/{name}")
    public Object getBeanByName(@PathVariable String name) {
        if (context.containsBean(name)) {
            return context.getBean(name).getClass().getName();
        } else {
            return "Bean not found: " + name;
        }
    }
}
