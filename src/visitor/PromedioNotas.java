package visitor;

import java.util.List;
import java.util.ArrayList;

/**
 * Elemento concreto del patrón Visitor.
 * Representa la operación de calcular el promedio de notas de un usuario.
 */
public class PromedioNotas extends Operacion {

    private int codigoUsuario;
    private List<Double> notas;
    private double promedio;

    public PromedioNotas(int codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
        this.notas = new ArrayList<>();
        this.promedio = 0.0;
    }

    public void agregarNota(double nota) {
        notas.add(nota);
    }

    public void calcularPromedio() {
        if (!notas.isEmpty()) {
            promedio = notas.stream()
                           .mapToDouble(Double::doubleValue)
                           .average()
                           .orElse(0.0);
        }
    }

    // Getters y Setters
    public int getCodigoUsuario() { return codigoUsuario; }
    public List<Double> getNotas() { return notas; }
    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) { this.promedio = promedio; }

    /**
     * Llama al método visitPromedioNotas del visitor con esta instancia.
     */
    @Override
    public void accept(Visitor visitor) {
        visitor.visitPromedioNotas(this);
    }

    @Override
    public String toString() {
        return "PromedioNotas{codigoUsuario=" + codigoUsuario +
               ", notas=" + notas + ", promedio=" + promedio + "}";
    }
}
