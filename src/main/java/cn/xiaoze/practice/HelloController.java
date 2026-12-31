package cn.xiaoze.practice;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.NotBlank;

@RestController

public class HelloController {
    @GetMapping("/hello")
    public String hello(@RequestParam("name") @NotBlank String name) {
        return "你好，" + name + "！";
    }

}
