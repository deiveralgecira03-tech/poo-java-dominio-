package com.entregasexpress.excepciones;

public class PedidoNoEncontradoException extends Exception {

    public PedidoNoEncontradoException(String orderCode) {
        super("ERROR: El código de pedido '" + orderCode + "' no existe en el sistema de entregas.");
    }
}