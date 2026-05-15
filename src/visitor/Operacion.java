package visitor;

/**
 * Clase abstracta base del patrón Visitor.
 * Representa un elemento que puede ser visitado (Element).
 * Las subclases concretas deben implementar el método accept.
 */
public abstract class Operacion {

    /**
     * Acepta un visitante y delega la operación al método visit correspondiente.
     * @param visitor el visitante que procesará este elemento
     */
    public abstract void accept(Visitor visitor);
}
