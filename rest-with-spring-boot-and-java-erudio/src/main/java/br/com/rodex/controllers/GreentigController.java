package br.com.rodex.controllers;

import br.com.rodex.model.Greenting;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreentigController {

    private static final String template="Hello, %s!";
    private final AtomicLong couter = new AtomicLong();


    @RequestMapping("/greenting")
    public Greenting greenting(
            @RequestParam(value = "", defaultValue = "Word")
            String name){
        return new Greenting(couter.incrementAndGet(), String.format(template, name));

    }
}
