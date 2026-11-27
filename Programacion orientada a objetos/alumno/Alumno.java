package alumno;
/**
 * @author Oscar Bort
 */
public class Alumno{
    private String nombre;
    private String apellido;
    private String DNI;
    private int id_alumno;
    private Curso curso;

    // Constructores

    // Completo o por defecto
    public Alumno (String nombre, String apellido, String DNI, int id_alumno, Curso curso){
        this.nombre = nombre;
        this.apellido = apellido;
        this.DNI = DNI;
        this.id_alumno = id_alumno;
        this.curso = curso;
    } 
    // Vacío
    public Alumno (){
        this.nombre = "";
        this.apellido = "";
        this.DNI = "";
        this.id_alumno = -1;
        this.curso = null;
    }
    // Copia de otro alumno
    public Alumno (Alumno copia){
        this.nombre = copia.nombre;
        this.apellido = copia.apellido;
        this.DNI = copia.DNI;
        this.id_alumno = copia.id_alumno;
        this.curso = copia.curso;
    }

    //gettes y setters

    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public String getDNI() {
        return DNI;
    }
    public int getId_alumno() {
        return id_alumno;
    }
    public Curso getCurso() {
        return curso;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setDNI(String dNI) {
        DNI = dNI;
    }
    public void setId_alumno(int id_alumno) {
        this.id_alumno = id_alumno;
    }
    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    // Métodos comunes
    @Override 
    public String toString(){
        String imprimir = "El alumno con ID " + id_alumno + " se llama " + nombre + " " + apellido + " con DNI " + DNI + " y sus asignaturas son:" + curso.toString();
        return imprimir;
    }

    @Override 
    public boolean equals(Object A){
        if (A == null) return false; // Comparamos que el objeto que nos mandan no sea null
        if (A == this) return true; // Comparamos que el objeto no sea el mismo que nos comparan.
        if (!(A.getClass().equals(this.getClass()))) return false; //Comparamos que la clase coincida (no nos pasen algo que no sea Alumno).
        Alumno aux = (Alumno) A; //Pasamos el objeto que nos han facilitado a un Alumno auxiliar, porque si no estamos comparando dos cosas diferentes
        return (aux.nombre.equals(this.nombre) && aux.apellido.equals(this.apellido) && aux.DNI.equals(this.DNI) && aux.id_alumno == this.id_alumno); // En este return si todo coincide devuelve true, si no coincide cualquiera de los cuatro, devuelve false.
    }

    // Métodos propios
    public void saludo(){
        System.out.println("El alumno " + nombre + " te saluda desde la entrada.");

    }

    public static void main(String[] args) {
        Asignatura BBDD = new Asignatura(1, "Base datos", 100, 1);
        Asignatura Programacion = new Asignatura(2, "Programación", 600, 1);
        Asignatura SSII = new Asignatura(3, "Sistemas Informáticos", 400, 1);
        Asignatura primeroDam [] = {BBDD, Programacion, SSII};

        Curso PrimDam = new Curso(1, "Primero DAM", "Almacén", primeroDam);
        Alumno Oscar = new Alumno("Oscar", "Bort", "20491729V", 1, PrimDam);

        System.out.println(Oscar.getCurso());
    }
}