package kz.aitu.university_managment.controlers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
@RestController
public class controler {
    @GetMapping("/index")
    public String print(){
        return "My first code in web server. Hello world!";
    }
    @PostMapping("/post")
    public String output(){
        return "Hello world!";
    }
}
