/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemasoperativos;

import java.util.InputMismatchException; // Importa la clase para manejar errores de entrada 
import java.util.Scanner; // Importa la clase para leer la entrada del usuario desde la consola.

/**
 * La clase principal que gestiona las operaciones de la lista.
 * Permite agregar, eliminar, editar y mostrar elementos.
 * @author OHM-ASTER
 */
public class SistemasOperativos {

    /**
     * @param args the command line arguments
     */
    // Variables de los métodos de la clase.
    static int tam, cont, opt; // tam: tamaño máximo del arreglo, cont: contador de elementos, opt: opción del menú.
    static String[] lista; // Arreglo para almacenar los elementos de tipo String.

    // Constructor de la clase. Se ejecuta al crear un nuevo objeto SistemasOperativos.
    public SistemasOperativos(int tam) {
        this.tam = tam; // Asigna el tamaño inicial de la lista.
        lista = new String[tam]; // Inicializa el arreglo con el tamaño especificado.
        cont = 0; // Inicializa el contador de elementos en 0.
    }

    // Método principal, punto de entrada del programa.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Crea un objeto Scanner para leer la entrada del usuario.

        int t = 0; // Variable para almacenar el tamaño ingresado por el usuario.
        boolean tamValido = false; // Bandera para controlar la validación del tamaño.
        do {
            try {
                System.out.println("ingresa el tamaño"); // Pide al usuario el tamaño de la lista.
                t = sc.nextInt(); // Intenta leer el siguiente entero.
                if (t <= 0) {
                    System.out.println("El tamaño debe ser un numero positivo. Intenta de nuevo.");
                } else {
                    tamValido = true; // Si el tamaño es válido, la bandera se pone en true para salir del bucle.
                }
            } catch (InputMismatchException e) { // Captura el error si el usuario no ingresa un número.
                System.out.println("Entrada no valida. Por favor, ingresa un numero entero.");
                sc.nextLine(); // Limpia el búfer de entrada para evitar un bucle infinito.
            }
        } while (!tamValido); // Repite el bucle hasta que se ingrese un tamaño válido.
        sc.nextLine(); // Consumir el salto de línea pendiente después de nextInt().

        // Crea una instancia de la clase para poder usar sus métodos.
        SistemasOperativos so = new SistemasOperativos(t);

        do {
            // Muestra el menú de opciones al usuario.
            System.out.println("1- add\n"
                    + "2- del\n"
                    + "3- edit\n"
                    + "4 show\n"
                    + "5- exit");

            try {
                opt = sc.nextInt(); // Intenta leer la opción del menú.
                sc.nextLine(); // Consumir el salto de línea.

                // Estructura de control para ejecutar la opción elegida.
                switch (opt) {
                    case 1:
                        agregar(sc); // Llama al método para agregar un elemento.
                        break;
                    case 2:
                        eliminar(); // Llama al método para eliminar el primer elemento.
                        break;
                    case 3:
                        editar(sc); // Llama al método para editar un elemento.
                        break;
                    case 4:
                        mostrar(); // Llama al método para mostrar la lista.
                        break;
                    case 5:
                        System.out.println("Saliendo del programa..."); // Mensaje de salida.
                        break;
                    default:
                        System.out.println("opcion no valida. por favor, elige una opcion del 1 al 5."); // Opción por defecto.
                }
            } catch (InputMismatchException e) { // Captura si la opción del menú no es un número.
                System.out.println("Opcion no valida. Por favor, ingresa un numero.");
                sc.nextLine(); // Limpia el búfer.
                opt = 0; // Asigna un valor no válido para que el bucle continúe.
            }
        } while (opt != 5); // El bucle se repite mientras la opción no sea '5'.
        sc.close(); // Cierra el objeto Scanner.
    }
    
    // Método para agregar un elemento a la lista.
    public static void agregar(Scanner sc) {
        if (cont >= tam) { // Comprueba si la lista está llena.
            System.out.println("la lista esta llena. no se pueden agregar mas elementos.");
            return; // Termina la ejecución del método.
        }
    
        String p;
        boolean entradaValida = false; // Bandera para validar la entrada.
        do {
            System.out.println("valor..");
            p = sc.nextLine(); // Lee el valor a agregar.
    
            if (p.contains(" ")) { // Comprueba si el valor contiene espacios.
                System.out.println("no puedes ingresar espacios. intenta de nuevo.");
            } else if (p.length() > tam) { // Comprueba si la longitud del valor excede el tamaño.
                System.out.println("superaste el tamano ingresado, intentalo de nuevo.");
            } else {
                lista[cont] = p; // Agrega el valor a la posición actual del contador.
                System.out.println("dato agregado: " + p + " en posicion: " + cont);
                cont++; // Incrementa el contador.
                entradaValida = true; // Si la entrada es válida, se sale del bucle.
            }
        } while (!entradaValida); // Repite hasta que la entrada sea válida.
    }
    
    // Método para eliminar el primer elemento de la lista.
    public static void eliminar() {
        if (cont <= 0) { // Comprueba si la lista está vacía.
            System.out.println("la lista esta vacia. no se pueden eliminar elementos.");
            return;
        }

        System.out.println("dato eliminado: " + lista[0]);
        // Mueve todos los elementos una posición a la izquierda para "eliminar" el primero.
        for (int i = 0; i < cont - 1; i++) {
            lista[i] = lista[i + 1];
        }
        lista[cont - 1] = null; // Limpia la última posición que ahora está duplicada.
        cont--; // Decrementa el contador.
    }

    // Método para editar un elemento de la lista.
    public static void editar(Scanner sc) {
        if (cont == 0) { // Comprueba si la lista está vacía.
            System.out.println("la lista esta vacia. no se pueden editar elementos.");
            return;
        }

        int pos = -1;
        boolean posValida = false; // Bandera para validar la posición.
        do {
            try {
                System.out.println("posicion a editar");
                pos = sc.nextInt(); // Lee la posición.
                sc.nextLine(); // Consumir el salto de línea.

                if (pos >= 0 && pos < cont) { // Comprueba si la posición está dentro del rango válido.
                    posValida = true;
                } else {
                    System.out.println("posicion no valida. Debe ser entre 0 y " + (cont - 1) + ".");
                }
            } catch (InputMismatchException e) { // Captura si la posición no es un número.
                System.out.println("Entrada no valida. Por favor, ingresa un numero entero.");
                sc.nextLine(); // Limpia el búfer.
            }
        } while (!posValida); // Repite hasta que se ingrese una posición válida.

        String p;
        boolean entradaValida = false; // Bandera para validar la nueva entrada.
        do {
            System.out.println("nuevo valor");
            p = sc.nextLine(); // Lee el nuevo valor.

            if (p.contains(" ")) { // Comprueba si el nuevo valor tiene espacios.
                System.out.println("no puedes ingresar espacios. el dato no fue editado.");
            } else if (p.length() > tam) { // Comprueba si la longitud del nuevo valor excede el tamaño.
                System.out.println("superaste el tamano ingresado. el dato no fue editado.");
            } else {
                System.out.println("dato editado: " + lista[pos] + " -> " + p);
                lista[pos] = p; // Reemplaza el valor en la posición especificada.
                entradaValida = true; // Si la entrada es válida, se sale del bucle.
            }
        } while (!entradaValida); // Repite hasta que la entrada sea válida.
    }

    // Método para mostrar todos los elementos de la lista.
    public static void mostrar() {
        if (cont > 0) { // Comprueba si la lista no está vacía.
            System.out.println("--- Contenido de la lista ---");
            // Itera sobre los elementos válidos y los imprime.
            for (int i = 0; i < cont; i++) {
                System.out.println("posicion: " + i + ", valor: " + lista[i]);
            }
            System.out.println("-----------------------------");
        } else {
            System.out.println("la lista esta vacia."); // Mensaje si la lista está vacía.
        }
    }
}