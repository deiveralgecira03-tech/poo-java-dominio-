package com.entregasexpress.modelo;

public class DeliveryOrder {

    // SEMANA 02: ATRIBUTOS PRIVADOS (Encapsulación)
    private String orderCode;
    private String origin;
    private String destination;
    private String status = "Pendiente";

    // SEMANA 03: ATRIBUTOS DE RELACIÓN
    private Client client;
    private Courier courier;

    // CONSTRUCTOR COMPLETO (S03)
    public DeliveryOrder(String orderCode, String origin, String destination, Client client, Courier courier) {
        this.orderCode = orderCode;
        this.origin = origin;
        this.destination = destination;
        this.client = client;
        this.courier = courier;
    }

    // GETTERS Y SETTERS (S02)
    public String getOrderCode() { return this.orderCode; }
    public String getOrigin() { return this.origin; }
    public String getDestination() { return this.destination; }
    public String getStatus() { return this.status; }
    public Client getClient() { return this.client; }
    public Courier getCourier() { return this.courier; }

    public void setDestination(String newDestination) { this.destination = newDestination; }
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("El pedido " + this.orderCode + " ha sido actualizado a: " + newStatus);
    }

    // MÉTODO SHOWINFO (S04)
    public void showInfo() {
        System.out.println("--- DETALLE DEL PEDIDO ---");
        System.out.println("Código: " + orderCode);
        System.out.println("Origen: " + origin);
        System.out.println("Destino: " + destination);
        System.out.println("Estado: " + status);

        this.client.showDetails();
        this.courier.showDetails();

        System.out.println("------------------------");
    }
}