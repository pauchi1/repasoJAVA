package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Estudiante;

public class TestEstudiante {

	public static void main(String[] args) {
		
		Estudiante e1 = new Estudiante("Mateo");
		e1.calificar(8.0);
		System.out.println("  ----Estudiante----  ");
		System.out.println(e1.getNombre());
		System.out.println("     ----Nota----     ");
		System.out.println(e1.getNota());
		System.out.println("   ----Resultado----  ");
		System.out.println(e1.getResultado());
		
		Estudiante e2 = new Estudiante("Alejandra");
		e2.calificar(6.6);
		System.out.println("  ----Estudiante----  ");
		System.out.println(e2.getNombre());
		System.out.println("     ----Nota----     ");
		System.out.println(e2.getNota());
		System.out.println("   ----Resultado----  ");
		System.out.println(e2.getResultado());
	}

}
