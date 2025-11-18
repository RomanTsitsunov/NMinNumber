package com.example.nminnumber;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    private final TestService testService;

    @Autowired
    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/test")
    public String getNMinNumber(@RequestParam("filePath") String filePath, @RequestParam("number") int n) {
        return testService.getNMinNumber(filePath, n);
    }
}
