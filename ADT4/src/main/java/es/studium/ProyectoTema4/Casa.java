package es.studium.ProyectoTema4;

import java.util.List;

/**
 * Clase Casa
 * Representa una casa con un nombre, un propietario
 * y una lista de habitaciones.
 */
public class Casa
{
    private String nombreCasa;
    private List<Habitacion> habitaciones;
    private Persona propietario;

    
    public Casa()
    {
    }

    // Constructor por parámetros
    public Casa(String nombreCasa, List<Habitacion> habitaciones, Persona propietario)
    {
        this.nombreCasa = nombreCasa;
        this.habitaciones = habitaciones;
        this.propietario = propietario;
    }

    // Getters y setters
    public String getNombreCasa()
    {
        return nombreCasa;
    }

    public void setNombreCasa(String nombreCasa)
    {
        this.nombreCasa = nombreCasa;
    }

    public List<Habitacion> getHabitaciones()
    {
        return habitaciones;
    }

    public void setHabitaciones(List<Habitacion> habitaciones)
    {
        this.habitaciones = habitaciones;
    }

    public Persona getPropietario()
    {
        return propietario;
    }

    public void setPropietario(Persona propietario)
    {
        this.propietario = propietario;
    }

    @Override
 // Método toString para mostrar información
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== CASA =====\n");
        sb.append("Nombre: ").append(nombreCasa).append("\n");
        sb.append("Propietario: ").append(propietario).append("\n");
        sb.append("Habitaciones:\n");

        for (Habitacion h : habitaciones) {
            sb.append(" - ").append(h).append("\n");
        }

        sb.append("================\n");
        return sb.toString();
    }
}