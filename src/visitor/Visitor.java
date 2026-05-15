package visitor;

/**
 * Interfaz del patrón Visitor.
 * Declara los métodos visit para cada tipo de Operacion concreta.
 */
public interface Visitor {

    /**
     * Visita un objeto de tipo PromedioNotas.
     * @param promedioNotas el elemento a visitar
     */
    void visitPromedioNotas(PromedioNotas promedioNotas);

    /**
     * Visita un objeto de tipo Horarios.
     * @param horarios el elemento a visitar
     */
    void visitHorarios(Horarios horarios);
}
