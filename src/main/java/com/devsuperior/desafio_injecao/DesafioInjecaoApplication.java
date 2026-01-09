package com.devsuperior.desafio_injecao;

import com.devsuperior.desafio_injecao.entities.Order;
import com.devsuperior.desafio_injecao.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;


@SpringBootApplication
public class DesafioInjecaoApplication implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

    public static void main(String[] args) {
        SpringApplication.run(DesafioInjecaoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Para garantir que o ponto seja o separador decimal (ex: 150.00)
        Locale.setDefault(Locale.US);

        // --- EXEMPLO 1 (Do PDF) ---
        // Code: 1034 | Basic: 150.00 | Discount: 20.0%
        Order order1 = new Order(1034, 150.00, 20.0);

        System.out.println("Pedido código " + order1.getCode());
        System.out.printf("Valor total: R$ %.2f%n", orderService.total(order1));

        // --- EXEMPLO 2 ---
        // Preencha com os dados do Exemplo 2 do PDF (Code: 2282...)
        Order order2 = new Order(2282,800.00,10.0);

        System.out.println("Pedido código " + order2.getCode());
        System.out.printf("Valor total: R$ %.2f%n", orderService.total(order2));

        // --- EXEMPLO 3 ---
        // Preencha com os dados do Exemplo 3 do PDF (Code: 1309...)
        Order order3 = new Order(1309,95.90,0.0);

        System.out.println("Pedido código " + order3.getCode());
        System.out.printf("Valor total: R$ %.2f%n", orderService.total(order3));
    }
}