package com.webdev.controller;

import org.springframework.web.bind.annotation.*;
import com.webdev.models.DTO.HelloRequest;
import com.webdev.models.DTO.HelloResponse;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class TestController {

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);

    }

    @GetMapping("/hello3")
    public String hello3(@RequestBody HelloRequest request){
        return String.format("Hello %s!", request.getName());
    }

    @GetMapping("/hello/{name}")
    public HelloResponse hello4(@PathVariable(value = "name") String name){
        HelloResponse response = new HelloResponse();
        response.setMessage(String.format("Hello %s!", name));
        return response;
    }

    @GetMapping("/hello5")
    public String hello5(){
        return "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>Hello, World!</title>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <h1>Hello World</h1>\n" +
                "    <p>This is my first web page.</p>\n" +
                "</body>\n" +
                "</html>";
    }
}
