package modelo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Horarios {
    private String horaInicio;
    private String horaFin;
    private Date fecha; // Se mantiene la fecha, eliminamos "dia"

    public Horarios(String horaInicio, String horaFin, Date fecha) {
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.fecha = fecha;
    }

    // Getters y Setters
    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    // Método para obtener el día de la semana cuando se necesite
    public String getDiaSemana() {
        SimpleDateFormat formatoDia = new SimpleDateFormat("EEEE", new Locale("es", "ES"));
        return formatoDia.format(fecha);
    }

    @Override
    public String toString() {
        return getDiaSemana() + " " + fecha.toString() + " de " + horaInicio + " a " + horaFin;
    }
}

