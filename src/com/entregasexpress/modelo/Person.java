package com.entregasexpress.modelo;

public abstract class Person {

    protected String name;
    protected String phone;

    public Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public void showDetails() {
        System.out.println("  Nombre: " + name);
        System.out.println("  Teléfono: " + phone);
    }
}