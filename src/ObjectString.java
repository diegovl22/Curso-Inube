public class ObjectString {
    /**
     * Método principal de la aplicacion
     * @param args Argumentos de línea de comandos (no se usa en esta aplicacion)
     *
     */
    public static void main(String[] args) {

        // === Manejo de Object String en Java ===

        // String literal (usa el String Pool)
        String x1 = "Hola";
        String x2 = "Hola";
        System.out.println("s1 == s2 -> " + (x1 == x2)); // ambos apuntan al mismo objeto en el string Pool

        // String creado con new (nuevo objeto en memoria heap)
        String x3 = new String("Hola");
        System.out.println("s1 == s3 -> " + x1 == x3); // false -> diferente referencia
        System.out.println("s1.equals(s3) -> " + x1.equals(x3)); // true -> contenido igual

        // Inmutabilidad de String
        String texto = "Java ";
        texto.concat(" es genial"); // no modifica el original
        System.out.println("\nTexto Original (inmutable): " + texto); // sigue siendo "Java"
        texto = texto.concat("es genial"); // reasignacion de valor en memoria
        texto += " es genial +++"; // reasignacion de valor en memoria
        texto += " en web"; // reasignacion de valor en memoria
        texto += " y en aplicacion"; // reasignacion de valor en memoria
        texto += " de escritorio"; // reasignacion de valor en memoria
        texto = texto.replace("+++", "fff");
        System.out.println("Texto reasignado: " + texto); // ahora si tiene el nuevo valor

        // Problema de concatenación en bucles
        String concatMat = "";
        for (int i = 0; i < 5; i++) {
            concatMat += i + " "; // crea un nuevo objeto string en cada iteracion
        }
        System.out.println("\nConcatenacion ineficiente " + concatMat);

        // Uso correcto con StringBuilder (mutable)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            sb.append(i).append(" ").append(" hola").append("como estas?")
                    .append("c")
                    .append("v");
        }
        System.out.println("Concatenacion eficiente con StringBuilder: " + sb.toString());

        // Comparacion de rendimiento (ejemplo básico)
        long inicio1 = System.nanoTime();
        String test1 = "";
        for (int i = 0; i < 1000; i++) {
            test1 += i; // mala práctica
        }
        long fin1 = System.nanoTime();

        long inicio2 = System.nanoTime();
        StringBuilder test2 = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            test2.append(i);
        }
        long fin2 = System.nanoTime();

        System.out.println("\nTiempo concatenacion con String (ns): " + (fin1 - inicio1));
        System.out.println("Tiene concatenacion con StringBuilder (ns): " + (fin2 - inicio2));

        // StringBuffer (similar a StringBuilder pero sincronizado - seguro en hilos)
        StringBuffer sbf = new StringBuffer("Thread-Safe");
        sbf.append("pero más lento");
        System.out.println("\nUso de StringBuffer: " + sbf);

        // === Ejercicio String Pool y Heap ===

        // Declaracion de Strings
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");
        String s4 = new String("Java");
        String s5 = new String("Java").intern();

        // Comparaciones con ==
        System.out.println("s1 == s2 -> " + s1 == s2); // Pool
        System.out.println("s1 == s3 -> " + s1 == s3); // Heap vs Pool
        System.out.println("s3 == s4 -> " + s1 == s4); // Heap distintos
        System.out.println("s1 == s5 -> " + s1 == s5); // Pool después de intern()

        // Comparaciones con equals()
        System.out.println("\ns1.equals(s2) -> " + s1.equals(s2));
        System.out.println("s1.equals(s3) -> " + s1.equals(s3));
        System.out.println("s1.equals(s4) -> " + s1.equals(s4));
        System.out.println("s1.equals(s5) -> " + s1.equals(s5));

        // Reasignacion y concatenacion
        s3 = s3 + "Programing"; //crea un nuevo objeto
        System.out.println("\nDespués de concatenar s3: " + s3);
        System.out.println("s3 == s4 -> " + (s3 == s4)); // ahora son distintos

        // 4. Internación después de concatenación
        String s6 = s3.intern();
        System.out.println("s6 (intern de s3 -> " + s6);
        System.out.println("s6 == s1 -> " + (s6 == s1)); // false porque el contenido es diferente






    }
}
