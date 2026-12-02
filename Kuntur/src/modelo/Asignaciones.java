
package modelo;

/**
 *
 * @author Bryan
 */
public class Asignaciones {
    private String codigoAsignacion;
    private String codigoMateria;
    private String codigoTutor;
    private String cedulaEstudiante;

    public Asignaciones(String codigoAsignacion, String codigoMateria, String codigoTutor) {
        this.codigoAsignacion = codigoAsignacion;
        this.codigoMateria = codigoMateria;
        this.codigoTutor = codigoTutor;
        this.cedulaEstudiante = cedulaEstudiante;
    }

    public Asignaciones() {
    }

    public String getCodigoAsignacion() {
        return codigoAsignacion;
    }

    public void setCodigoAsignacion(String codigoAsignacion) {
        this.codigoAsignacion = codigoAsignacion;
    }

    public String getCodigoMateria() {
        return codigoMateria;
    }

    public void setCodigoMateria(String codigoMateria) {
        this.codigoMateria = codigoMateria;
    }

    public String getCodigoTutor() {
        return codigoTutor;
    }

    public void setCodigoTutor(String codigoTutor) {
        this.codigoTutor = codigoTutor;
    }

    public String getCedulaEstudiante() {
        return cedulaEstudiante;
    }

    public void setCedulaEstudiante(String cedulaEstudiante) {
        this.cedulaEstudiante = cedulaEstudiante;
    }

    @Override
    public String toString() {
        return "Asignaciones{" + "codigoAsignacion=" + codigoAsignacion + ", codigoMateria=" + codigoMateria + ", codigoTutor=" + codigoTutor + ", cedulaEstudiante=" + cedulaEstudiante + '}';
    }
    
}
