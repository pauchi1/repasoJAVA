package com.cmc.repaso.test;

import com.cmc.repaso.entidades.validacion;

public class TestValidacion {

	public static void main(String[] args) {
		
		validacion v1 = new validacion();
		
		boolean va1 = v1.validarMonto(250.0);
		boolean va2 = v1.validarMonto(-35.0);
		
		System.out.println("el primer monto es; " + va1);
		System.out.println("el primer monto es; " + va2);
	}
}
