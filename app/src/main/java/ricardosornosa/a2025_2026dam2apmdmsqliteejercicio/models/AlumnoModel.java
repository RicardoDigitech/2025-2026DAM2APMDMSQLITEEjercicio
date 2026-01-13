package ricardosornosa.a2025_2026dam2apmdmsqliteejercicio.models;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "alumnos")
public class AlumnoModel {
    @DatabaseField(columnName = "id", generatedId = true)
    private int id;
    @DatabaseField(columnName = "nombre", canBeNull = false)
    private String nombre;
    @DatabaseField(columnName = "apellidos", canBeNull = false)
    private String apellidos;
    @DatabaseField(columnName = "nota_1", canBeNull = false)
    private double nota1;
    @DatabaseField(columnName = "nota_2", canBeNull = false)
    private double nota2;
    @DatabaseField(columnName = "nota_3", canBeNull = false)
    private double nota3;
    @DatabaseField(columnName = "nota_final", canBeNull = false)
    private double notaFinal;

    public AlumnoModel() {
    }

    public AlumnoModel(String nombre, String apellidos, double nota1, double nota2, double nota3) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.notaFinal = (nota1 + nota2 + nota3) / 3;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }

    public void actualizarNotaFinal() {
        this.notaFinal = (this.nota1 + this.nota2 + this.nota3) / 3;
    }

    @Override
    public String toString() {
        return "AlumnoModel{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", nota1=" + nota1 +
                ", nota2=" + nota2 +
                ", nota3=" + nota3 +
                ", notaFinal=" + notaFinal +
                '}';
    }
}
