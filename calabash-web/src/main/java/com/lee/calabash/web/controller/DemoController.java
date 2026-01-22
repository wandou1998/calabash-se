package com.lee.calabash.web.controller;

import com.lee.af.dubbo.service.DemoDubboService;
import com.lee.calabash.web.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class DemoController {
    @Autowired
    private DemoDubboService demoDubboService;

    @GetMapping("/dubbo")
    public String dubboTest() {
        return demoDubboService.sayHello("dubbo");
    }

    @GetMapping("/test")
    public String test() {
        return "hello";
    }
}
