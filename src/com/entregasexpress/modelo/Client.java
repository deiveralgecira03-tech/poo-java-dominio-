package com.entregasexpress.modelo;

public class Client extends Person {

    private String address;

    public Client(String name, String phone, String address) {
        super(name, phone);
        this.address = address;
    }

    @Override
    public void showDetails() {
        System.out.println("\n--- DETALLE DEL CLIENTE (Heredado) ---");
        super.showDetails();
        System.out.println("  Dirección: " + this.address);
    }
}