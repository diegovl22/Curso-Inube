public class DatosTipoWrapper {
    /**
     * Método principal de la aplicacion
     * @param args Argumentos de línea de comandos (no se usa en esta aplicacion)
     *
     */
    public static void main(String[] args) {

        // === Tipos de Datos Wrappers en Java ===

        // Byte
        Byte edad = 25;
        System.out.println("\nByte edad: " + edad);
        System.out.println("Byte MAX_VALUE = " + Byte.MAX_VALUE);

        // Short
        Short anio =2025;
        System.out.println("\nShort anio: " + anio);
        System.out.println("Short MIN_VALUE = " + Short.MIN_VALUE);

        // Integer
        Integer poblacionCiudad = 1_500_000;
        System.out.println("\nInteger poblacion Ciudad: " + poblacionCiudad);
        System.out.println("Integer parseInt(\"123\") = " + Integer.parseInt("123")); // String - int
        System.out.println("Integer toHexString(255) = " + Integer.toHexString(255)); // Decimal - Hex

        // Long
        Long poblacionMundial = 8_000_000_000L;
        System.out.println("\nLong poblacionMundial: " + poblacionMundial);
        System.out.println("Long compare(100L, 200L) = "+ Long.compare(100L, 200L)); // -1

        // Float
        Float precio = 99.99f;
        System.out.println("\nFloat precio: " + precio);
        System.out.println("Float isNaN(0.0ff / 0.0f) = " + Float.isNaN(0.0f / 0.0f));

        // Double
        Double pi = 3.1415;
        System.out.println("\nDouble pi: " + pi);
        System.out.println("Double value0f(\"2.718\") =  " + Double.valueOf("2.718"));

        // Character
        Character inicial = 'C';
        System.out.println("\nCharacter inicial: " + inicial);
        System.out.println("Character.isLetter('9') = " + Character.isLetter('9'));
        System.out.println("Character.toLowerCase('A') = " + Character.toLowerCase('A'));

        // Boolean
        Boolean esJavaGenial = Boolean.TRUE;
        System.out.println("\nBoolean esJavaGenial: " + esJavaGenial);
        System.out.println("Boolean.paseBoolean(\"false\") = " + Boolean.parseBoolean("false"));

        // === Operacion con Wrappers ===
        System.out.println("\n=== Operaciones con Wrappers ===");

        Integer x = 10;
        Integer y = 20;

        // Autoboxing y unboxing
        int suma = x + y; // detrás de cámaras se desempaqueta (unboxing)
        System.out.println("suma (x + y) = " + suma);

        // Comparaciones
        System.out.println("x.compareTo(y) = " + x.compareTo(y)); // -1
        System.out.println("x.equals(y) = " + x.equals(y)); // false

        // Convertir de tipos
        String str = x.toString();
        System.out.println("x.toString() = " + str);

        int numero = Integer.parseInt("11234");
        System.out.println("Integer.parseInt(\"1234\") = " + numero);


    }
}
