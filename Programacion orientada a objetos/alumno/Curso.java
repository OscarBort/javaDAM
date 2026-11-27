package alumno;

import java.util.Arrays;

/**
 * @author Oscar Bort
 * @since 1.0
 * @see Alumno
 */
public class Curso {
    private int idCurso;
    private String nombre;
    private String aula;
    private Asignatura asignaturas [];

    public Curso (int id, String nombre, String aula, Asignatura asignaturas []){
        if (id > 0) this.idCurso = id;
        else this.idCurso = -1;
        this.nombre = nombre;
        this.aula = aula;
        this.asignaturas = asignaturas;
    }

    public void Curso (){
        this.idCurso = -1;
        this.nombre = "";
        this.aula = "";
        this.asignaturas = new Asignatura[0];
    }

    public void Curso (Curso copia){
        this.idCurso = copia.idCurso;
        this.nombre = copia.nombre;
        this.aula = copia.aula;
        this.asignaturas = copia.asignaturas;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setAula(String aula) {
        this.aula = aula;
    }
    public void setAsignaturas(Asignatura[] asignaturas) {
        this.asignaturas = asignaturas;
    }
    public int getIdCurso() {
        return idCurso;
    }
    public String getNombre() {
        return nombre;
    }
    public String getAula() {
        return aula;
    }
    public Asignatura[] getAsignaturas() {
        return asignaturas;
    }

    //Así podemos imprimir el vector se supone.
    @Override 
    /*public String toString(){
        return  "\nCurso:\n---------" +
                "\nID: " + idCurso +
                "\nNombre: " + nombre + 
                "\nAula: " + aula +
                "\nAsignaturas: " + Arrays.toString(asignaturas);
    }*/
   //Este es más fácil de formatear, para usar el Arrays.toString() tenemos que mirar también como tenemos el toString de Asignatura.
   public String toString(){
        String imprimir =   "\nCurso:\n---------" +
                            "\nID: " + idCurso +
                            "\nNombre: " + nombre + 
                            "\nAula: \t" + aula;

        for (int i = 0; i < asignaturas.length; i++){
            imprimir += "\nID " + (i+1) + ":\t" + asignaturas[i].getNombre();
        }
        return imprimir;
   }

   public boolean equals(Object c){
        if (c == null) return false;
        if (c == this) return true;
        if (c.getClass().equals(this.getClass())) return false;
        Curso aux = (Curso) c;
        if (aux.asignaturas.length != this.asignaturas.length) return false;

        //Los arrays se comparan con la case Arrays.equals y pasándole ambos vectores entre paréntesis.
        // Si no, hay que hacer un for que nos indique una a una si hay algo diferente.
        if (aux.idCurso == this.idCurso && aux.nombre.equals(this.nombre) && aux.aula.equals(this.aula) && Arrays.equals(aux.asignaturas, this.asignaturas)) return true;
        else return false;
   }

   public static void main(String[] args) {
        Asignatura BBDD = new Asignatura(1, "Base datos", 100, 1);
        Asignatura Programacion = new Asignatura(2, "Programación", 600, 1);
        Asignatura SSII = new Asignatura(3, "Sistemas Informáticos", 400, 1);
        Asignatura primeroDam [] = {BBDD, Programacion, SSII};

        Curso PrimDam = new Curso(1, "Primero DAM", "Almacén", primeroDam);

        System.out.println(PrimDam.toString());
   }
}
