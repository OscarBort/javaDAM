package alumno;

public class Asignatura {
    private int idAsignatura;
    private String nombre;
    private int horas;
    private int curso;

    public Asignatura (int id, String nombre, int horas, int curso){
        this.idAsignatura = id;
        this.nombre = nombre;
        this.horas = horas;
        if (curso < 1 || curso > 2) this.curso = 0;
        else this.curso = curso;
    }
    public Asignatura (){
        this.idAsignatura = -1;
        this.nombre = "";
        this.horas = 0;
        this.curso = 0;
    }
    public Asignatura (Asignatura copia){
        this.idAsignatura = copia.idAsignatura;
        this.nombre = copia.nombre;
        this.horas = copia.horas;
        this.curso = copia.curso;
    }

    public int getIdAsignatura(){
        return idAsignatura;
    }
    public String getNombre(){
        return nombre;
    }
    public int getHoras(){
        return horas;
    }
    public int getCurso(){
        return curso;
    }
    public void setIdAsgnatura (int id){
        this.idAsignatura = id;
    }
    public void setNombre (String nombre){
        this.nombre = nombre;
    }
    public void setHoras (int horas){
        this.horas = horas;
    }
    public void setCurso (int curso){
        this.curso = curso;
    }

    @Override 
    public String toString(){
        return "\nAsignatura:\n------------\nID: " + idAsignatura + "\nnombre: " + nombre + "\ncurso: " + curso + "\nhoras: " + horas + "\n";
    } 

    @Override 
    public boolean equals(Object A){
        if (A == null) return false;
        if (A == this) return true;
        if (!(A.getClass().equals(this.getClass()))) return false;
        Asignatura aux = (Asignatura) A;
        if (aux.idAsignatura == this.idAsignatura && aux.nombre.equals(this.nombre) && aux.horas == this.horas && aux.curso == this.curso) return true;
        else return false;
    }

    public static void main(String[] args) {
         Asignatura BBDD = new Asignatura(1, "Base datos", 100, 1);
         Asignatura Programacion = new Asignatura(2, "Programación", 600, 1);
        Asignatura SSII = new Asignatura(3, "Sistemas Informáticos", 400, 1);

        // Asignatura primeroDam [] = {BBDD, Programacion, SSII};

        System.out.println(BBDD);
        System.out.println(BBDD.getClass());
    }
}
