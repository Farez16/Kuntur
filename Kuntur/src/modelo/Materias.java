package modelo;

public class Materias {

    private String Idmateria;
    private String nombremateria;
    private String nivelEducativo;

    public Materias() {
    }

    public Materias(String Idmateria, String nombremateria, String nivelEducativo) {
        this.Idmateria = Idmateria;
        this.nombremateria = nombremateria;
        this.nivelEducativo = nivelEducativo;
    }

    public String getIdmateria() {
        return Idmateria;
    }

    public void setIdmateria(String Idmateria) {
        this.Idmateria = Idmateria;
    }

    public String getNombremateria() {
        return nombremateria;
    }

    public void setNombremateria(String nombremateria) {
        this.nombremateria = nombremateria;
    }

    public String getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(String nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }
    

}
