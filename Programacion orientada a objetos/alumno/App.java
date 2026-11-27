package alumno;

public class App {
    public static void main(String[] args) {

        Asignatura BBDD = new Asignatura(1, "Base datos", 100, 1);
        Asignatura Programacion = new Asignatura(2, "Programación", 600, 1);
        Asignatura SSII = new Asignatura(3, "Sistemas Informáticos", 400, 1);
        Asignatura primeroDam [] = {BBDD, Programacion, SSII};

        Curso PrimDam = new Curso(1, "Primero DAM", "Almacén", primeroDam);
        //Pruebas de la clase alumno
        Alumno Oscar = new Alumno("Oscar", "Bort", "20491729V", 1, PrimDam);
        Alumno Pepe = new Alumno ("Pepe", "Navarro", "784595874D", 2, PrimDam);
        Alumno V = new Alumno (Pepe);
        System.out.println(Oscar.toString());
        /*System.out.println(V);
        System.out.println(Oscar.equals(V));
        Oscar.saludo();
        V.setNombre("V");
        V.setApellido("de Vendetta");
        V.setDNI("85214796R");
        V.setId_alumno(87);
        System.out.println(V.getNombre());
        System.out.println(V.getApellido());
        System.out.println(V.getDNI());
        System.out.println(V.getId_alumno());*/
    }
}
