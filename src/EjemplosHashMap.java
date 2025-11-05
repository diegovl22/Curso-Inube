import java.util.HashMap;

public class EjemplosHashMap
{
    public static void main(String[] args) {
        // Crear un HashMap donde la clave es String y el valor es Integer
        HashMap<String, Integer> edades = new HashMap<>();

        // Agregar elementos
        edades.put("Oscar", 25);
        edades.put("Maria", 30);
        edades.put("Carlos", 28);

        // Obtener un valor por su clave
        int edadOscar = edades.get("Oscar");
        System.out.println("Edad de Oscar: " + edadOscar);

        // Verificar si una clave existe
        if (edades.containsKey("Maria")) {
            System.out.println("Maria está en el mapa.");
        }

        // Eliminar una clave
        edades.remove("Carlos");

        // Recorrer el mapa
        for (String nombre : edades.keySet()) {
            System.out.println(nombre + " tiene " + edades.get(nombre) + " años ");
        }

        // Tamaño de HashMap
        System.out.println("Tamaño de mapa: " + edades.size());

        /*
        | Metodo                        | Descripción                                    |
        ------------------------------- | ---------------------------------------------- |
        | 'put(K clave, V valor)'       | Inserta o reemplaza un valor.                  |
        | 'get(Object clave)'           | Obtiene el valor asociado.                     |
        | 'remove(object clave)'        | Elimina una entrada.                           |
        | 'containsKey(Object clave)'   | Verifica si existe una clave.                  |
        | 'containsValue(Object valor)' | Verifica si existe un valor.                   |
        | 'size()'                      | Devuelve cuántos pares hay.                    |
        | 'clear()'                     | Elimina todos los elementos.                   |
        | 'keySet()'                    | Devuelve un 'Set' con las claves.              |
        | 'values()'                    | Devuelve una colección con los valores.        |
        | 'entrySet()'                  | Devuelve un 'Set' de pares 'Map.Entry<K,V>'.   |
         */

    }
}

