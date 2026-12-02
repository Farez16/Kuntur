package modelo;

public class Estudiante extends Persona {

    private NivelEducativoEstu nivelEducativo; // Ahora el nivel educativo es un objeto de tipo NivelEducativoEstu

    public Estudiante() {
    }

    public NivelEducativoEstu getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(NivelEducativoEstu nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    @Override
    public String toString() {
        return "Estudiante{" + "nivelEducativo=" + nivelEducativo + '}';
    }
    
}

