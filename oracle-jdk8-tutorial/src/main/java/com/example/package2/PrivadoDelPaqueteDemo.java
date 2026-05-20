package com.example.package2;

public class PrivadoDelPaqueteDemo {
	
	public static void main(String[] args) {
		
		/* El modificador de acceso por defecto, es decir, el privado del paquete, hace que un elemento
		 * solo sea accesible desde las clases que se encuentran dentro del mismo paquete, pero no
		 * desde las clases que se encuentran en otros paquetes */
		
		// La siguiente linea de codigo no compila porque la clase Persona se encuentra en otro paquete
		// y ademas la clase Persona tiene el modificador de acceso por defecto, es decir, el privado del paquete
		// lo cual hace que la clase Persona no sea accesible desde esta clase PrivadoDelPaqueteDemo
		// Persona persona = new Persona();
		
//		System.out.println(New Persona().nombre);
		
		
	
		
	}
	

}
