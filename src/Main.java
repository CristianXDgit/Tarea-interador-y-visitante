import bd.ConexionBD;
import bd.EditarBD;
import iterator.*;
import modelo.Usuario;
import visitor.*;

/**
 * Clase principal que demuestra el funcionamiento de los dos patrones
 * implementados: ITERATOR y VISITOR.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   Sistema de Gestión - Patrones de Diseño   ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────────
        // PATRÓN ITERATOR
        // ─────────────────────────────────────────────────────────────────────
        System.out.println("══════════ PATRÓN ITERATOR ══════════\n");

        // 1. Crear usuarios
        Usuario prof1 = new Usuario(101, "Ana Martínez",  "Calle 10 #5-20", "3001234567");
        Usuario prof2 = new Usuario(102, "Carlos López",  "Av. 80 #12-45",  "3109876543");
        Usuario est1  = new Usuario(201, "Laura Gómez",   "Cra. 15 #32-10", "3207654321");
        Usuario est2  = new Usuario(202, "Juan Pérez",    "Calle 45 #8-90", "3153456789");
        Usuario est3  = new Usuario(201, "Sofia Ramos",   "Calle 20 #1-11", "3184567890");

        // 2. Poblar UsersInfo (colección)
        UsersInfo usersInfo = new UsersInfo();
        usersInfo.agregarProfesor(prof1);
        usersInfo.agregarProfesor(prof2);
        usersInfo.agregarEstudiante(est1);
        usersInfo.agregarEstudiante(est2);
        usersInfo.agregarEstudiante(est3);

        // 3. Usar el iterador de PROFESORES (código 101)
        System.out.println(">>> Iterando profesores con código 101:");
        UsuarioIterador itProfesor = usersInfo.createProfesorIterador(101);
        while (itProfesor.hasNext()) {
            System.out.println("  " + itProfesor.getNext());
        }

        // 4. Usar el iterador de ESTUDIANTES (código 201)
        System.out.println("\n>>> Iterando estudiantes con código 201:");
        UsuarioIterador itEstudiante = usersInfo.createEstudianteIterador(201);
        while (itEstudiante.hasNext()) {
            System.out.println("  " + itEstudiante.getNext());
        }

        // 5. Operaciones BD
        System.out.println("\n>>> Operaciones en base de datos:");
        EditarBD editorBD = new EditarBD();
        editorBD.insertar(usersInfo);
        System.out.println();
        editorBD.actualizar(usersInfo);
        ConexionBD.getInstancia().desconectar();

        // ─────────────────────────────────────────────────────────────────────
        // PATRÓN VISITOR
        // ─────────────────────────────────────────────────────────────────────
        System.out.println("\n══════════ PATRÓN VISITOR ══════════\n");

        // 1. Crear el visitor concreto
        Visitor visitor = new OperacionVisitor();

        // 2. Crear y configurar un PromedioNotas
        PromedioNotas promedio = new PromedioNotas(201);
        promedio.agregarNota(4.5);
        promedio.agregarNota(3.8);
        promedio.agregarNota(4.0);
        promedio.agregarNota(3.2);

        // 3. Crear y configurar un Horarios
        Horarios horarios = new Horarios(101);
        horarios.agregarHorario("Lunes 08:00 - 10:00  | Matemáticas");
        horarios.agregarHorario("Miércoles 14:00-16:00 | Física");
        horarios.agregarHorario("Viernes 10:00 - 12:00 | Lab. Programación");

        // 4. Aplicar el visitor a cada Operacion
        System.out.println(">>> Visitando PromedioNotas:");
        promedio.accept(visitor);

        System.out.println("\n>>> Visitando Horarios:");
        horarios.accept(visitor);

        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║               Ejecución finalizada          ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
