package modelo;

import java.util.List;

public class Tutoria {

    private String idTutoria;
    private Horarios horario;
    private String nombretutor;
    private String observacion;
    private String calificacionEstu;
    private String estado;
    private String nombreMateria;
    private String listaEstudiantes;
    private String temaTuto;
    private String nivelEducativo;
    private String descripcion;
    private String asistencia;
    private String cedulaEstudiante; 
    private String codigoAsignacion;
    
    
    
    

    public Tutoria() {
    }

    public Tutoria(String idTutoria, Horarios horario, String nombretutor, String observacion, String calificacionEstu, String estado, String nombreMateria, String listaEstudiantes, String temaTuto, String nivelEducativo, String descripcion, String asistencia, String cedulaEstudiante, String codigoAsignacion) {
        this.idTutoria = idTutoria;
        this.horario = horario;
        this.nombretutor = nombretutor;
        this.observacion = observacion;
        this.calificacionEstu = calificacionEstu;
        this.estado = estado;
        this.nombreMateria = nombreMateria;
        this.listaEstudiantes = listaEstudiantes;
        this.temaTuto = temaTuto;
        this.nivelEducativo = nivelEducativo;
        this.descripcion = descripcion;
        this.asistencia = asistencia;
        this.cedulaEstudiante = cedulaEstudiante;
        this.codigoAsignacion = codigoAsignacion;
        
    }

    public String getIdTutoria() {
        return idTutoria;
    }

    public void setIdTutoria(String idTutoria) {
        this.idTutoria = idTutoria;
    }

    public Horarios getHorario() {
        return horario;
    }

    public void setHorario(Horarios horario) {
        this.horario = horario;
    }

    public String getNombretutor() {
        return nombretutor;
    }
    public String getCedulaEstudiante() {
        return cedulaEstudiante;
    }

    public void setCedulaEstudiante(String cedulaEstudiante) {
        this.cedulaEstudiante = cedulaEstudiante;
    }

    public void setNombretutor(String nombretutor) {
        this.nombretutor = nombretutor;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getCalificacionEstu() {
        return calificacionEstu;
    }

    public void setCalificacionEstu(String calificacionEstu) {
        this.calificacionEstu = calificacionEstu;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }

    public String getListaEstudiantes() {
        return listaEstudiantes;
    }

    public void setListaEstudiantes(String listaEstudiantes) {
        this.listaEstudiantes = listaEstudiantes;
    }

    public String getTemaTuto() {
        return temaTuto;
    }

    public void setTemaTuto(String temaTuto) {
        this.temaTuto = temaTuto;
    }

    public String getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(String nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAsistencia() {
        return asistencia;
    }

    public void setAsistencia(String asistencia) {
        this.asistencia = asistencia;
    }
    public void setCodigoAsignacion(String codigo) {
        this.codigoAsignacion = codigo;
    }
    
    public String getCodigoAsignacion() {
        return codigoAsignacion;
    }
}
  
   