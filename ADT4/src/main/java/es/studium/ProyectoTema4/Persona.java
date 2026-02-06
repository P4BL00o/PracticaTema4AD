package es.studium.ProyectoTema4;

/**
 * Clase Persona
 * Representa a una persona con un nombre.
 * Esta clase será utilizada tanto para el propietario de la casa
 * como para las personas que ocupan las habitaciones.
 */
public class Persona
{
    // Atributo privado
    private String nombre;

    // Constructor vacío 
    public Persona()
    {
    }

    // Constructor por parámetros
    public Persona(String nombre)
    {
        this.nombre = nombre;
    }

    // Getter
    public String getNombre()
    {
        return nombre;
    }

    // Setter
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    // Método toString para mostrar información
    @Override
    public String toString() {
        return "Persona { nombre = '" + nombre + "' }";
    }
}