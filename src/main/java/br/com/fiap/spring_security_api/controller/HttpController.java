package br.com.fiap.spring_security_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HttpController {
    @GetMapping("/public")
    public String publicRoute(){
        return "<h1>PESSOA QUE NÃO CONHEÇO, você está acessando área publica do app!</h1>";
    }

    @GetMapping("/private")
    public String privateRoute(){
        return "<h1>Rota privada, somente pessoas autorizadas!</h1>";
    }

   @GetMapping("/admin")
   public String adminRoute(){
        return "<h1>ADMIN, você está acessando área administrativa do app!</h1>";
   }

    @GetMapping("/user")
    public String userRoute(){
        return "<h1>USER, você está acessando área geral do app!</h1>";
    }

    @GetMapping("/login")
    public String loginRoute(){
        return "<h1>LOGIN!</h1>";
    }
}
