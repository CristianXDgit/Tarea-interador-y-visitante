package modelo;

/**
 * Clase base que representa un Usuario del sistema.
 * Patrón: usado como elemento base en el patrón Iterator.
 */
public class Usuario {

    private int codigo;
    private String nombre;
    private String direccion;
    private String telefono;

    public Usuario() {}

    public Usuario(int codigo, String nombre, String direccion, String telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Getters
    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    // Setters
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return "Usuario{codigo=" + codigo + ", nombre='" + nombre +
               "', direccion='" + direccion + "', telefono='" + telefono + "'}";
    }
}
