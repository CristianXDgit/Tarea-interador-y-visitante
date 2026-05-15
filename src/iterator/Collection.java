package iterator;

/**
 * Interfaz Collection del patrón Iterator.
 * Define los métodos para crear iteradores de profesores y estudiantes.
 */
public interface Collection {

    /**
     * Crea un iterador para recorrer los profesores filtrados por código.
     * @param codigo Código del profesor a buscar
     * @return UsuarioIterador para profesores
     */
    UsuarioIterador createProfesorIterador(int codigo);

    /**
     * Crea un iterador para recorrer los estudiantes filtrados por código.
     * @param codigo Código del estudiante a buscar
     * @return UsuarioIterador para estudiantes
     */
    UsuarioIterador createEstudianteIterador(int codigo);
}
