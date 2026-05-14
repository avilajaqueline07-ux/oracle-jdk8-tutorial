package com.example;

public class App {

	public static void main(String[] args) {
		/**
		 * ¿Como crear o instanciar objetos ? Invocando o llamando a un constructor de
		 * la clase del tipo de objeto que queremos crear A modo de ejemplo: Queremos
		 * crear un objeto de tipo Persona, para lo cual vamos a llamar o invocar al
		 * constructor de la clase perosna ¿Que es un construtor? Es un metodo que tiene
		 * el mismo nombre de la clase. Por defecto, todas las clases tienen un
		 * constructor implicito sin parametros, que te han otorgado gratuitamente y que
		 * pierdes en cunto creas otro constructor
		 * 
		 * Para crear un o intanciar el objeto, el constructor hay que prefijarlo con el
		 * operador new
		 */
		int x = 45;

		/**
		 * En la sentencia que aparece a continuacion, la creacion o instancia del
		 * objeto persona tiene lugar a traves de la sentencia new Persona(), es decir,
		 * a tarves del invocion del constructor de la clase persona. Y la variable
		 * persona1 NO ES EL OBJETO, es una referencia, que en algunos lenguajes de
		 * programacion como C++ se le llama un puntero, o apuntador, porque apunta a la
		 * direccion de memoria donde reside el objeto creado Y, tambien, a traves de la
		 * variable persona1 es que puedo acceder a los elementos que estan en la clase
		 * Persona, utilizando el operador punto (.)
		 */

		Persona persona1 = new Persona();
		// Para mostrar el nombre de la persona
		System.out.println();
		System.out.println("el nombre de la perona es:" + persona1.nombre);

		Persona persona2 = new Persona("Juan", "Perez", 1.70);
		System.out.println("el nombre de la persona 2 es: " + persona2.nombre);

		/* Seguandanparte del ejercicio estudiante */

		/* Creando objeto estudiante */

		Estudiante estudiante1 = new Estudiante();

		// Para mostrar el nombtre del estudiante 1

		System.out.println("el nombre del estudiante es" + estudiante1.nombre);

		// cambiando el nombre del estudiante

		estudiante1.nombre = "Margarita";

		System.out.println("Se a camabiado el nombre del estudiante a: " + estudiante1.nombre);

		Estudiante estudiante2 = new Estudiante();

		System.out.println("el nombre del estudiante 2 es " + estudiante2.nombre);

		/*
		 * Para crear un objeto estudiente y en el mismo momento asignarle un nombre,
		 * por ejemplo, tiene que existir el constructor
		 */

		Estudiante estudiante3;

		estudiante3 = new Estudiante();

		double xx = 3.14;

		Estudiante estudiante4;
		estudiante4 = new Estudiante();

		Estudiante estudiante5;
		estudiante5 = new Estudiante("Pepe");
		System.out.println("estudiante 5 es " + estudiante5.nombre);
		
		
		
		Estudiante estudiante6;
		
		estudiante6 = new Estudiante("Sara", "Rojas", "Reyes", 2, Facultad.CIENCIAS);
		
		Estudiante estudiante7;
		
		 estudiante7 = new Estudiante("Vanesa", "Paredes", "Agreda", 4, Facultad.MATEMATICAS);
		

	}
}
