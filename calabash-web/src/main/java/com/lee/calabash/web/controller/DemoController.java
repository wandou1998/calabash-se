package com.lee.calabash.web.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.lee.af.dubbo.service.DemoDubboService;
import com.lee.af.dubbo.service.dto.UserDto;
import com.lee.calabash.web.service.DemoService;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/demo")
public class DemoController {

    @DubboReference
    private DemoDubboService demoDubboService;

    @GetMapping("/dubbo")
    public String dubboTest() {
        return demoDubboService.sayHello("dubbo");
    }

    @GetMapping("/dubbo/user")
    public String GetUser() {
        UserDto user = demoDubboService.getUser(new UserDto(2, "1111"));
        log.info("user:{}", user);
        return "Sucess!";
    }

    @GetMapping("/test")
    public String test() {
        return "hello";
    }
}
