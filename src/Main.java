/**
 * Clase principal del proyecto
 * Auto: Diego Antonio Ibarra Martinez
 * Version: 1.0
 */


public class Main {
    public static void main(String[] args) {
        /**
         * Metodo principal de aplicacion
         * @param arg argumentos de linea de comandos(no se usan en esta aplicacion)
         */

        byte edad =25;
        // El byte es un entero pequeño que va del -120 al 127, ocupa un byte "8 bits"
        System.out.println("byte edad = " + edad);

        short anio = 1900;
        // Es un tipo de entero mediano que va desde el -32768 al 32767, ocupa 2 bytes
        System.out.println("short anio = " + anio);

        int dia = 2020;
        // Va desde el -2,147,483,648 al 2,147,483,647, ocupa 4 bytes
        System.out.println("int dia = " + dia);

        // long: Entero muy grande, ocupa 8 bytes
        long poblacionMundial = 8_000_000_000L; // nota la "L" al final
        System.out.println("long poblacionMundial = " + poblacionMundial);

        // float: Número decimal de 32 bits (menos preciso que double)
        float precio = 12.5f; // nota la "f" al final
        System.out.println("float precio = " + precio);

        // double: Número decimal de 64 bits (más preciso)
        double pi = 3.1415;
        System.out.println("double pi = " + pi);

        // char: Caracter unico en Unicode (16 bits)
        char inicial = 'C';
        System.out.println("char inicial = " + inicial);

        // boolean: Valor lógico true/false
        boolean esJavaGenial =  true;
        System.out.println("boolean esJavaGenial = " + esJavaGenial);

        // === Operaciones Basicas ===
        int suma = edad + anio;// byte y short se convierten en int en operaciones
        System.out.println("Operacion suma = edad + año = " + suma);

        int resta = edad - anio; // byte y short se convierten en int en operaciones
        System.out.println("Operaciones resta: año - edad" + resta);

        double divisison = pi / 2;
        System.out.println("Operacion division: p1 / 2 = " + divisison);

        double multiplicacion = pi * 2;
        System.out.println("Operaciones multiplicacion: p1 * 2 = " + multiplicacion);

        boolean comparacion = poblacionMundial > 1_000_000_000;
        System.out.println("¿La poblacion de la ciudad es mayor a 1,000,000? " + comparacion);

        // Convertir de un tipo a otro (casting)
        int preciEntero = (int) precio; // se trunca la parte decimal de 99.99


    }
}