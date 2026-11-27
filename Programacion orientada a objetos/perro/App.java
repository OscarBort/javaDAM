package perro;
public class App{
    public static void main(String[] args) {
        Perro miPerro = new Perro("Mastin", "Vodka", 12, "Rojo");
        Perro miPerroVacio = new Perro();
        Perro miCopia = new Perro(miPerro);

        System.out.println(miPerro.getNombre());

        miPerroVacio.setNombre("Pepe");


        System.out.println(miPerro.toString());
        System.out.println(miCopia);

        if (miPerro.equals(miCopia)) System.out.println("Come on");
    }

}