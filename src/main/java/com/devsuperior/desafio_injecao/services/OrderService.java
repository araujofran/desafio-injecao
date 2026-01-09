package com.devsuperior.desafio_injecao.services;

import com.devsuperior.desafio_injecao.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private ShippingService shippingService;

    public double total(Order order){

        Double frete = shippingService.shipment(order);//valor do desconto
        Double valorBasicoComDesconto = order.getBasic()- (order.getBasic() * (order.getDiscount() / 100.0));
        Double valorTotal = valorBasicoComDesconto + frete;

        return valorTotal;
    }
}
