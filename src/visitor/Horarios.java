package visitor;

import java.util.List;
import java.util.ArrayList;

/**
 * Elemento concreto del patrón Visitor.
 * Representa la operación de gestión de horarios de un usuario.
 */
public class Horarios extends Operacion {

    private int codigoUsuario;
    private List<String> horarios;

    public Horarios(int codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
        this.horarios = new ArrayList<>();
    }

    public void agregarHorario(String horario) {
        horarios.add(horario);
    }

    public void eliminarHorario(String horario) {
        horarios.remove(horario);
    }

    // Getters y Setters
    public int getCodigoUsuario() { return codigoUsuario; }
    public List<String> getHorarios() { return horarios; }
    public void setHorarios(List<String> horarios) { this.horarios = horarios; }

    /**
     * Llama al método visitHorarios del visitor con esta instancia.
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visitHorarios(this);
    }

    @Override
    public String toString() {
        return "Horarios{codigoUsuario=" + codigoUsuario +
               ", horarios=" + horarios + "}";
    }
}
