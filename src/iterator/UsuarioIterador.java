package iterator;

import modelo.Usuario;

/**
 * Interfaz del patrón Iterator.
 * Define los métodos para recorrer una colección de Usuarios.
 */
public interface UsuarioIterador {

    /**
     * Retorna el siguiente Usuario en la iteración.
     * @return Usuario siguiente
     */
    Usuario getNext();

    /**
     * Verifica si hay más elementos en la colección.
     * @return true si hay más elementos, false en caso contrario
     */
    boolean hasNext();
}
