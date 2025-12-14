package com.entregasexpress.main;

// Imports de la jerarquía de productos (S04)
import com.entregasexpress.modelo.DeliveryOrder;
import com.entregasexpress.modelo.Client;
import com.entregasexpress.modelo.Courier;
// Import del servicio (S05)
import com.entregasexpress.servicio.OrderService;
// Imports de excepciones (S07)
import com.entregasexpress.excepciones.PedidoNoEncontradoException;
// Imports de utilidades (S08)
import com.entregasexpress.util.OrderUtils;
// Import para la entrada de datos por consola (S09)
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("--- SISTEMA DE GESTIÓN DE ENTREGAS (S09) ---");

        // Inicialización de Servicio y Scanner
        OrderService expressService = new OrderService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true; // Controla el bucle principal

        // --- PRECARGA DE DATOS (Para que el menú no inicie vacío) ---
        Client c1 = new Client("Deiver Stip", "310-555-6677", "Carrera 90 #12-34");
        Courier r1 = new Courier("Ricardo Motos", "320-999-8877", "ABC-123", true);
        DeliveryOrder order1 = new DeliveryOrder("DEL-001", "Origen A", "Destino Z", c1, r1);
        order1.updateStatus("En Tránsito");
        expressService.addOrder(order1);

        DeliveryOrder order2 = new DeliveryOrder("DEL-002", "Origen B", "Destino Y", new Client("Laura", "300-111-2233", "Av. Suba"), new Courier("Andrea", "311-444-5566", "BICI-001", true));
        order2.updateStatus("Pendiente");
        expressService.addOrder(order2);
        // Fin de precarga --------------------------------

        // --- BUCLE PRINCIPAL DEL MENÚ (while) ---
        while (running) {
            System.out.println("\n==================================");
            System.out.println("| MENÚ PRINCIPAL - ELIGE UNA OPCIÓN |");
            System.out.println("==================================");
            System.out.println("1. Registrar nuevo pedido");
            System.out.println("2. Listar todos los pedidos");
            System.out.println("3. Buscar pedido por código (S07: Excepción)");
            System.out.println("4. Buscar pedidos por estado (S08: Búsqueda avanzada)");
            System.out.println("5. Calcular costo de entrega (S08: Estático)");
            System.out.println("6. Salir");
            System.out.print("Opción: ");

            // Usamos try-catch (S07) para capturar si el usuario ingresa texto en lugar de número
            try {
                // Se lee la opción como String y se convierte a int
                int option = Integer.parseInt(scanner.nextLine());

                // --- ESTRUCTURA DE CONTROL SWITCH ---
                switch (option) {
                    case 1:
                        // Llama al método que lee datos de la consola
                        expressService.registerNewOrder(scanner);
                        break;
                    case 2:
                        expressService.listAllOrders();
                        break;
                    case 3:
                        // Lógica de búsqueda con manejo de excepción (S07)
                        System.out.print("Ingrese código a buscar (Ej: DEL-001): ");
                        String codeToFind = scanner.nextLine();

                        try {
                            DeliveryOrder foundOrder = expressService.findOrder(codeToFind);
                            System.out.println(" Pedido Encontrado:");
                            foundOrder.showInfo();
                        } catch (PedidoNoEncontradoException e) {
                            // Muestra el mensaje de la excepción personalizada
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 4:
                        // Lógica de búsqueda de S08
                        System.out.print("Ingrese estado a buscar (Ej: Pendiente): ");
                        String statusToFind = scanner.nextLine();
                        List<DeliveryOrder> foundList = expressService.findOrdersByStatus(statusToFind);

                        if (foundList.isEmpty()) {
                            System.out.println("No se encontraron pedidos con el estado '" + statusToFind + "'.");
                        } else {
                            System.out.println("\n--- RESULTADOS DE BÚSQUEDA ---");
                            foundList.forEach(DeliveryOrder::showInfo);
                        }
                        break;
                    case 5:
                        // Lógica de método estático (S08)
                        System.out.print("Ingrese la distancia del trayecto en KM: ");
                        // Usamos try-catch para la entrada de número
                        try {
                            double distance = Double.parseDouble(scanner.nextLine());
                            double cost = OrderUtils.calculateDeliveryCost(distance);
                            System.out.printf("El costo estimado de la entrega es: $%.2f%n", cost);
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Ingrese un número válido para la distancia.");
                        }
                        break;
                    case 6:
                        running = false; // Detiene el bucle
                        System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un número de opción válido.");
            }
        }

        scanner.close(); // Cierra el scanner al salir
    }
}