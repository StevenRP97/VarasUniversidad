package uam.semana14A;

public class Evaluacion {
    private String materia;
    private double nota;

    public Evaluacion() {
    }

    public Evaluacion(String materia, double nota) {
        this.materia = materia;
        this.nota = nota;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Evaluacion{" + "materia=" + materia + ", nota=" + nota + '}';
    }
}