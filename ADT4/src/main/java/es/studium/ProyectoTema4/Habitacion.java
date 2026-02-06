package es.studium.ProyectoTema4;

/**
 * Clase Habitacion
 * Representa una habitación dentro de una casa.
 * Incluye nombre, piso, si tiene ventana y la persona que la ocupa.
 */
public class Habitacion
{
    private String nombreHabitacion;
    private Integer pisoHabitacion;
    private Boolean tieneVentana;
    private Persona persona; // Persona que ocupa la habitación

    // Constructor vacío
    public Habitacion()
    {
    }

    // Constructor por parámetros
    public Habitacion(String nombreHabitacion, Integer pisoHabitacion,
                      Boolean tieneVentana, Persona persona)
    {
        this.nombreHabitacion = nombreHabitacion;
        this.pisoHabitacion = pisoHabitacion;
        this.tieneVentana = tieneVentana;
        this.persona = persona;
    }

    // Getters y setters
    public String getNombreHabitacion()
    {
        return nombreHabitacion;
    }

    public void setNombreHabitacion(String nombreHabitacion)
    {
        this.nombreHabitacion = nombreHabitacion;
    }

    public Integer getPisoHabitacion()
    {
        return pisoHabitacion;
    }

    public void setPisoHabitacion(Integer pisoHabitacion)
    {
        this.pisoHabitacion = pisoHabitacion;
    }

    public Boolean getTieneVentana()
    {
        return tieneVentana;
    }

    public void setTieneVentana(Boolean tieneVentana)
    {
        this.tieneVentana = tieneVentana;
    }

    public Persona getPersona()
    {
        return persona;
    }

    public void setPersona(Persona persona)
    {
        this.persona = persona;
    }

    @Override
    // Método toString para mostrar información
    public String toString() {
        return "Habitacion {" +
                "\n  nombreHabitacion = '" + nombreHabitacion + '\'' +
                ",\n  pisoHabitacion = " + pisoHabitacion +
                ",\n  tieneVentana = " + tieneVentana +
                ",\n  persona = " + persona +
                "\n}";
    }
}