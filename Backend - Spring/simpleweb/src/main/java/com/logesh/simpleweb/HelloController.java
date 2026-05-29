package com.logesh.simpleweb;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HelloController {

    @GetMapping("/")
    public String getHello() {
        return "Hello World!";
    }

    @GetMapping("info")
    public String getInfo() {
        String OS = System.getProperty("os.name");
        String JavaVersion = System.getProperty("java.version");

        return "OS: " + OS + ", Java Version: " + JavaVersion;
    }
}
