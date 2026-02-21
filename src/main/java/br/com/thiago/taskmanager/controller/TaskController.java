package br.com.thiago.taskmanager.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    @GetMapping("/index")
   public String index() {
       return "Executando o projeto Spring Boot";
   }
}
