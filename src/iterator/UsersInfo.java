package iterator;

import modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase concreta que implementa Collection.
 * Patrón Iterator: ConcreteCollection.
 * Almacena y gestiona listas separadas de Profesores y Estudiantes,
 * y delega la creación de iteradores a CondorIterator.
 */
public class UsersInfo implements Collection {

    private List<Usuario> profesores;
    private List<Usuario> estudiantes;

    public UsersInfo() {
        this.profesores = new ArrayList<>();
        this.estudiantes = new ArrayList<>();
    }

    // ─── Gestión de profesores ───────────────────────────────────────────────

    public void agregarProfesor(Usuario profesor) {
        profesores.add(profesor);
    }

    public List<Usuario> getProfesores() {
        return profesores;
    }

    // ─── Gestión de estudiantes ──────────────────────────────────────────────

    public void agregarEstudiante(Usuario estudiante) {
        estudiantes.add(estudiante);
    }

    public List<Usuario> getEstudiantes() {
        return estudiantes;
    }

    // ─── Implementación de Collection ────────────────────────────────────────

    /**
     * Crea un iterador sobre los profesores, filtrando por código.
     */
    @Override
    public UsuarioIterador createProfesorIterador(int codigo) {
        List<Usuario> filtrados = new ArrayList<>();
        for (Usuario u : profesores) {
            if (u.getCodigo() == codigo) {
                filtrados.add(u);
            }
        }
        return new CondorIterator(filtrados);
    }

    /**
     * Crea un iterador sobre los estudiantes, filtrando por código.
     */
    @Override
    public UsuarioIterador createEstudianteIterador(int codigo) {
        List<Usuario> filtrados = new ArrayList<>();
        for (Usuario u : estudiantes) {
            if (u.getCodigo() == codigo) {
                filtrados.add(u);
            }
        }
        return new CondorIterator(filtrados);
    }
}
