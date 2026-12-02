package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Item;

public class TestItem {

	public static void main(String[] args) {
		
		Item i1 = new Item();
		i1.setNombre("pan de chocolate");
		i1.setProductosActuales(20);
		System.out.println("=== Valores iniciales - pan de chocolate ===");
		i1.imprimir();
		i1.vender(5);
        System.out.println("=== Tras vender 5 panchitos de chocolate ===");
        i1.imprimir();

        i1.devolver(2);
        System.out.println("=== Tras devolver 2 panchitos de chocolate ===");
        i1.imprimir();

        Item i2 = new Item();
        i2.setNombre("Aguacate");
        i2.setProductosActuales(20);

        System.out.println("=== Valores iniciales - Aguacate ===");
        i2.imprimir();

        i2.vender(8);
        System.out.println("=== Tras vender 8 aguacates ===");
        i2.imprimir();

        i2.devolver(3);
        System.out.println("=== Tras devolver 3 aguacates ===");
        i2.imprimir();
	}

}
