package modelo;

public class GraficosEstyTut {

    private int totalTutores;
    private int totalEstudiantes;

    public GraficosEstyTut(int totalTutores, int totalEstudiantes) {
        this.totalTutores = totalTutores;
        this.totalEstudiantes = totalEstudiantes;
    }

    public GraficosEstyTut() {
    }
    

    public int getTotalTutores() {
        return totalTutores;
    }

    public void setTotalTutores(int totalTutores) {
        this.totalTutores = totalTutores;
    }

    public int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    public void setTotalEstudiantes(int totalEstudiantes) {
        this.totalEstudiantes = totalEstudiantes;
    }
}
