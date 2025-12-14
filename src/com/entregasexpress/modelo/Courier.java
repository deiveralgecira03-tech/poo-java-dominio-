package com.entregasexpress.modelo;

public class Courier extends Person {

    private String vehiclePlate;
    private boolean isAvailable;

    public Courier(String name, String phone, String vehiclePlate, boolean isAvailable) {
        super(name, phone);
        this.vehiclePlate = vehiclePlate;
        this.isAvailable = isAvailable;
    }

    @Override
    public void showDetails() {
        System.out.println("\n--- DETALLE DEL DOMICILIARIO (Heredado) ---");
        super.showDetails();
        System.out.println("  Placa: " + vehiclePlate);
        System.out.println("  Disponible: " + (isAvailable ? "Sí" : "No"));
    }
}