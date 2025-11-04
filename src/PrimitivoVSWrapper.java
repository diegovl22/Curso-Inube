public class PrimitivoVSWrapper {
    /**
     * Método principal de la aplicacion
     * @param args Argumentos de línea de comandos (no se usa en esta aplicacion)
     *
     */
    public static void main(String[] args) {

        // === Tipos de Datos Primitivos vs Wrappers en Java ===

        // Declaraciones básica
        int primitivoInt = 10;  // Tipo primitivo
        Integer wrapperInt = 10;  // Tipo Wrapper (autoboxing)

        System.out.println("Int primitivoInt: " + primitivoInt);
        System.out.println("Integer primitivoInt: " + wrapperInt);

        // Autoboxing y unboxing
        Integer autoBox = primitivoInt; // autoboxing (int - Integer)
        int unBox = wrapperInt; // unboxing (Integer - int)
        System.out.println("\nAutoboxing int - Integer = "  + autoBox);
        System.out.println("Unboxing Integer - int = "  + unBox);

        // Comparaciones
        int a = 100;
        int b = 100;
        Integer x = 100;
        Integer y = 100;
        Integer z = 200;

        System.out.println("\nComparaciones:");
        System.out.println("a == b - " + (a == b)); // true (primitivos comparan valor)
        System.out.println("x == y - " + (x == y)); // true (caché -128 a 127)
        System.out.println("x == z - " + (x == z)); // false
        System.out.println("x.equals(y) - " + x.equals(y)); // true (compara valor contenido)
        System.out.println("x.equals(z) - " + x.equals(z)); // false

        // Operaciones aritméticas
        int sumaPrimitivos = a + b;
        Integer sumaWrapper = x + y; // unboxing autmático al operar
        System.out.println("\nSuma primitivos (a+b) = " + sumaPrimitivos);
        System.out.println("Suma wrapper (x+y) = " + sumaWrapper);

        // Conversion de String a número
        String numeroTexto = "123";
        int numPrimitivo = Integer.parseInt(numeroTexto);
        Integer numWrapper = Integer.valueOf(numeroTexto);
        System.out.println("\nConversión de String:");
        System.out.println("Integer.parseInt(\"123\") - " + numPrimitivo);
        System.out.println("Integer.valueOf(\"123\") - " + numWrapper);

        // Uso en colecciones (solo Wrappers funcionan en colecciones genéricas)
        java.util.List<Integer> lista = new java.util.ArrayList<>();
        lista.add(10); // autoboxing: int - Integer
        lista.add(20);
        lista.add(30);

        System.out.println("\nLista con Wrappers:");
        for (Integer n : lista) {
            System.out.println("Elemento: " + n);
        }

        // Nullability (solo los Wrappers pueden ser null)
        Integer puedeSerNull = null;
        System.out.println("\nWrapper con null permitido:");
        System.out.println("Integer puedeSerNull = " + puedeSerNull);

        // Si descomentas esta linea, dará NullPointerException
        // int primitivoNull = puedeSerNull

    }
}




