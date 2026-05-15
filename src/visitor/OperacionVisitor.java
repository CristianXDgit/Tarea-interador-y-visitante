package visitor;

/**
 * Visitor concreto del patrón Visitor.
 * Implementa las operaciones específicas para cada tipo de elemento.
 */
public class OperacionVisitor implements Visitor {

    /**
     * Procesa un objeto PromedioNotas:
     * calcula el promedio y muestra el resultado.
     */
    @Override
    public void visitPromedioNotas(PromedioNotas promedioNotas) {
        promedioNotas.calcularPromedio();
        System.out.println("=== Procesando Promedio de Notas ===");
        System.out.println("  Usuario código : " + promedioNotas.getCodigoUsuario());
        System.out.println("  Notas          : " + promedioNotas.getNotas());
        System.out.printf ("  Promedio       : %.2f%n", promedioNotas.getPromedio());
        System.out.println("====================================");
    }

    /**
     * Procesa un objeto Horarios:
     * muestra los horarios registrados del usuario.
     */
    @Override
    public void visitHorarios(Horarios horarios) {
        System.out.println("=== Procesando Horarios ===");
        System.out.println("  Usuario código : " + horarios.getCodigoUsuario());
        System.out.println("  Horarios       :");
        if (horarios.getHorarios().isEmpty()) {
            System.out.println("    (sin horarios registrados)");
        } else {
            horarios.getHorarios().forEach(h -> System.out.println("    - " + h));
        }
        System.out.println("===========================");
    }
}
