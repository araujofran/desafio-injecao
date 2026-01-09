package com.devsuperior.desafio_injecao.services;

import com.devsuperior.desafio_injecao.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order) {

        // Regra 1: Abaixo de 100.00
        if (order.getBasic() < 100.0) {
            return 20.0;
        }
        // Regra 2: Menor que 200.00 ( já sei que é >= 100 pelo if anterior)
        // OBS: O PDF diz "exclusive", ou seja, < 200.00
        else if (order.getBasic() < 200.0) {
            return 12.0;
        }
        // Regra 3: 200.00 ou mais
        else {
            return 0.0;
        }
    }
}