package iterator;

import modelo.Usuario;
import java.util.List;

/**
 * Implementación concreta de UsuarioIterador.
 * Patrón Iterator: ConcreteIterator.
 * Permite recorrer una lista de Usuarios.
 */
public class CondorIterator implements UsuarioIterador, Collection {

    private List<Usuario> usuarios;
    private int posicion = 0;

    public CondorIterator(List<Usuario> usuarios) {
        this.usuarios = usuarios;
        this.posicion = 0;
    }

    /**
     * Retorna el siguiente usuario y avanza el puntero.
     */
    @Override
    public Usuario getNext() {
        if (!hasNext()) {
            return null;
        }
        return usuarios.get(posicion++);
    }

    /**
     * Verifica si quedan elementos por recorrer.
     */
    @Override
    public boolean hasNext() {
        return posicion < usuarios.size();
    }

    /**
     * Crea un iterador filtrando usuarios con rol Profesor por código.
     */
    @Override
    public UsuarioIterador createProfesorIterador(int codigo) {
        List<Usuario> profesores = usuarios.stream()
                .filter(u -> u.getCodigo() == codigo)
                .collect(java.util.stream.Collectors.toList());
        return new CondorIterator(profesores);
    }

    /**
     * Crea un iterador filtrando usuarios con rol Estudiante por código.
     */
    @Override
    public UsuarioIterador createEstudianteIterador(int codigo) {
        List<Usuario> estudiantes = usuarios.stream()
                .filter(u -> u.getCodigo() == codigo)
                .collect(java.util.stream.Collectors.toList());
        return new CondorIterator(estudiantes);
    }
}
