import java.util.List;

public class Bucles {

    public static void main(String[] args) {

        // === Ejemplos de Bucles ===

        // While
        int contador = 1;

        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++; // Importante incrementar para evitar bucle infinito
        }

        // Do while
        int numero = 1;
        do {
            System.out.println("Numero: " + numero);
            numero++;
        } while (numero <= 5);

        // For Clásico
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteración: " + i);
        }

        // for-each (enhanced for)
        String[] frutas = {"Manzana", "Banana", "Naranja", "Cereza"};

        for (String fruta : frutas) {
            System.out.println("Fruta: " + fruta);
        }

        List<String> nombres = List.of("Ana", "Pedro", "Luis", "Mario");

        // for-each para listas
        nombres.forEach(System.out::println);

        // for-each para listas
        nombres.forEach(n -> System.out.println(n.toLowerCase()));

        // Stream (desde Java 8)
        // Stream forEach con lambda
        nombres.stream()
                .forEach(nombre -> System.out.println("Nombre: " + nombre));

        // Stream Filtrar y recorrer
        System.out.println("\nNombres con más de 3 letras:");
        nombres.stream()
                .filter(n -> n.length() == 3)
                .forEach(System.out::println);

        // Usa for-each cuando solo necesitan recorrer la colección, sin indices.
        // Usa while o do-while si no sabes cuántas iteraciones habrá (ejemplo: leer hasta que el usuario escriba "Salir".
        // Evita bucles infinitos asegurandore de actualizar la condicion dentro del ciclo.
        // Prefiere Streams cuando necesites operaciones de filtrado, mapeo o transformaciones en colecciones.
        // No mezcles demasiada lógica dentro del bucle - extrae a métodos si es necesario.
    }
}
