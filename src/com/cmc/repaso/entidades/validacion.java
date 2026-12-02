package com.cmc.repaso.entidades;

public class validacion {
	
	public boolean validarMonto (double monto) {
		
		if(monto > 0) {
			return true;
			
		} else {
		return false;
		}
	}
}
