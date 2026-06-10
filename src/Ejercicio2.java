import java.util.ArrayDeque;
///
/// Método que verifica si una cadena de texto
/// es palíndroma usando una pila.
///
/// Un texto es palíndromo cuando se lee igual
/// de izquierda a derecha y de derecha a izquierda.
///
/// Ejemplo:
/// texto -> radar
/// return -> true
///
/// texto -> computacion
/// return -> false
///
/// Restricción:
/// USAR SOLO PILAS COMO ESTRUCTURA AUXILIAR
///
/// Lógica esperada:
/// 1. Crear una pila de caracteres.
/// 2. Recorrer el texto carácter por carácter.
/// 3. Insertar cada carácter en la pila.
/// 4. Sacar los caracteres de la pila para formar
///    el texto invertido.
/// 5. Comparar el texto original con el texto invertido.
/// 6. Si son iguales, retornar true.
/// 7. Si son diferentes, retornar false.
///
public class Ejercicio2 {

    public boolean esPalindromo(String texto) {

        ArrayDeque<Character> pila = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
        }

        String invertido = "";

        while (!pila.isEmpty()) {
            invertido += pila.pop();
        }

        return texto.equals(invertido);
    }
}