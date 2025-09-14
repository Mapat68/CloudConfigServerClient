package ru.netology.ClientDemo.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")

public class DemoController {

    @Value("${correct.versions}")
private String fromConfiguration;
    @GetMapping
    public String getVersionConfig() {
        return fromConfiguration;
    }
}
