package br.com.fiap.spring_security_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@RestController
public class HttpController {
    @GetMapping("/public")
    public String publicRoute(){
        return "<h1>Rota pública, sinta-se livre para acessar!</h1>";
    }

    @GetMapping("/private")
    public String privateRoute(){
        return "<h1>Rota privada, somente pessoas autorizadas!</h1>";
    }
}
