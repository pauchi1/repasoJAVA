package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Producto;

public class TestProducto {

	public static void main(String[] args) {
		Producto producto1 = new Producto("Café molido", 12.50);
        System.out.println("Producto: " + producto1.getNombre());
        System.out.println("Precio normal: " + producto1.getPrecio());
        System.out.println("Precio con 15% de descuento: " + producto1.calcularPrecioPromo(15));

        producto1.setPrecio(-20.0);
        System.out.println("Precio negativo: " + producto1.getPrecio());
        System.out.println("Precio con 10% de descuento: " + producto1.calcularPrecioPromo(10));
	}

}
