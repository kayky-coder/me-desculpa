package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestHeader;
import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
public class OlaController {


    private final String chaveCorreta = System.getenv().getOrDefault("CHAVE_SECRETA", "chave-local-dev");
    private int saldo = 500;
    private List<CompraRequest> compras = new ArrayList<>();

    @GetMapping("/ola")
    public String ola() {
        return "Olá! O back-end está funcionando 🌻";
    }

    @GetMapping("/saldo")
    public int getSaldo() {
        return saldo;
    }

    @PostMapping("/comprar")
    public ResponseEntity<String> comprar(@RequestBody CompraRequest compra) {
        int preco = compra.getPreco();

        if (preco <= 0) {
            return ResponseEntity.badRequest().body("Preço inválido. O preço deve ser maior que zero.");
        }
        if (preco > 1000) {
            return ResponseEntity.badRequest().body("Preço acima do limite permitido.");
        }
        if (preco > saldo) {
            return ResponseEntity.badRequest().body("Saldo insuficiente para realizar a compra.");
        }

        saldo = saldo - preco;
        compra.setDataHora(java.time.LocalDateTime.now());
        compras.add(compra);
        return ResponseEntity.ok("Compra realizada com sucesso! Saldo restante: " + saldo);
    }

    @GetMapping("/compras")
    public ResponseEntity<?> getCompras(@RequestHeader(value = "X-Chave-Secreta", required = false) String chave) {

        if (chave == null || !chave.equals(chaveCorreta)) {
            return ResponseEntity.status(401).body("Acesso não autorizado.");
        }

        return ResponseEntity.ok(compras);
    }

    @PostMapping("/resetar")
    public ResponseEntity<String> resetar(@RequestHeader(value = "X-Chave-Secreta", required = false) String chave) {

        if (chave == null || !chave.equals(chaveCorreta)) {
            return ResponseEntity.status(401).body("Acesso não autorizado.");
        }

        saldo = 500;
        compras.clear();
        return ResponseEntity.ok("Saldo resetado para 500 e compras limpas!");
    }
}
