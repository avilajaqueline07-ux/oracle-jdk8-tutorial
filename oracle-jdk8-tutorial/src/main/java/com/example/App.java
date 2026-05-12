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
		

	}
}
