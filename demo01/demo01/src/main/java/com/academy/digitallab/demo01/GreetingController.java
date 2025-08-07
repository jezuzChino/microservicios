package com.academy.digitallab.demo01;

import org.springframework.web.bind.annotation.*;

import java.util.concurrent.atomic.AtomicLong;

@RestController //Sirve para definir que esta clase es un servicio REST
@RequestMapping (value = "greeting") //Sirve para definir el PATH de nuestro ENDPOINT
public class GreetingController {
    /**
    * counter : id autoincremental
    * */
    private final AtomicLong counter = new AtomicLong();
    /**
     * template: plantilla para enviar saludos
     * */
    private static final String template = "Hello %s";

    /**
     * @GetMapping : metodo http (Get, Put, Delete, Post..)
     * @RequestParam : Para capturar la variable que se enviara por la url
     * name : valor esperado
     * world : valor por default
     * */
    @GetMapping //Definir metodo http
    public Greeting greeting(@RequestParam(value = "name", defaultValue = "World") String name){
        return new Greeting(counter.incrementAndGet(), String.format(template,name));
    }
}
