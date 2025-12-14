package com.entregasexpress.servicio;

import com.entregasexpress.modelo.DeliveryOrder;
import com.entregasexpress.modelo.Client; // Necesario para S09
import com.entregasexpress.modelo.Courier; // Necesario para S09
import com.entregasexpress.excepciones.PedidoNoEncontradoException;
import java.util.ArrayList;
import java.util.Scanner; // Necesario para S09

public class OrderService {

    private ArrayList<DeliveryOrder> orderList;

    public OrderService() {
        this.orderList = new ArrayList<>(); // Inicialización crucial
    }

    public void addOrder(DeliveryOrder order) {
        this.orderList.add(order);
        System.out.println(" Pedido " + order.getOrderCode() + " añadido al sistema.");
    }

    public void listAllOrders() {
        if (orderList.isEmpty()) {
            System.out.println("El sistema no tiene pedidos registrados.");
            return;
        }
        System.out.println("\n--- LISTADO COMPLETO DE PEDIDOS (" + orderList.size() + " Total) ---");
        for (DeliveryOrder order : orderList) {
            order.showInfo();
        }
    }

    // S09: Método para registrar un nuevo pedido interactivo
    public void registerNewOrder(Scanner scanner) {
        System.out.println("\n--- REGISTRO DE NUEVO PEDIDO ---");

        System.out.print("Ingrese código del pedido (ej: DEL-004): ");
        String code = scanner.nextLine();
        System.out.print("Ingrese origen: ");
        String origin = scanner.nextLine();
        System.out.print("Ingrese destino: ");
        String destination = scanner.nextLine();

        // Datos del Cliente (Simplificado)
        System.out.println("\n-- Datos del Cliente --");
        System.out.print("Nombre del Cliente: ");
        String clientName = scanner.nextLine();
        System.out.print("Teléfono del Cliente: ");
        String clientPhone = scanner.nextLine();
        System.out.print("Dirección de Entrega: ");
        String clientAddress = scanner.nextLine();
        Client newClient = new Client(clientName, clientPhone, clientAddress);

        // Datos del Domiciliario (Simplificado)
        System.out.println("\n-- Datos del Domiciliario --");
        System.out.print("Nombre del Domiciliario: ");
        String courierName = scanner.nextLine();
        System.out.print("Placa del Vehículo: ");
        String courierPlate = scanner.nextLine();
        Courier newCourier = new Courier(courierName, "N/A", courierPlate, true);

        DeliveryOrder newOrder = new DeliveryOrder(code, origin, destination, newClient, newCourier);
        addOrder(newOrder);
        System.out.println("\n✅ Pedido " + code + " registrado exitosamente.");
    }

    // S07: Búsqueda segura con excepción personalizada
    public DeliveryOrder findOrder(String orderCode) throws PedidoNoEncontradoException {
        for (DeliveryOrder order : orderList) {
            if (order.getOrderCode().equals(orderCode)) {
                return order;
            }
        }
        throw new PedidoNoEncontradoException(orderCode);
    }

    // S08: Búsqueda avanzada por estado
    public ArrayList<DeliveryOrder> findOrdersByStatus(String status) {
        ArrayList<DeliveryOrder> filteredList = new ArrayList<>();
        System.out.println("\n--- BUSCANDO PEDIDOS CON ESTADO: " + status + " ---");
        for (DeliveryOrder order : orderList) {
            if (order.getStatus().equalsIgnoreCase(status)) {
                filteredList.add(order);
            }
        }
        return filteredList;
    }
}