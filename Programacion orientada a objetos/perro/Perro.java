package perro;
/**
 * @author Oscar Bort
 */
// Aquí creamos la clase perro y definimos las carácterísticas que debe tener con cada tipo de dato asociado.
public class Perro {
    private String raza;
    private String nombre;
    private int edad;
    private String color;

    /*Vamos a hacer tres constructores para el usuario.
    Constructor por defecto con todos los datos */
    /**
     * @param raza Recibe la raza del perro en un String
     * @param nombrePerro Recibe el nombre que se le da al perro en un String
     * @param edadPerro Recibe la edad del perro en un int
     * @param colorPerro Recibe el color del perro en un String
     */
    public Perro(String raza, String nombrePerro, int edadPerro, String colorPerro) {
        this.raza = raza;
        this.nombre = nombrePerro;
        this.edad = edadPerro;
        this.color = colorPerro;
    }

    /*Constructor vacío para que al llamarlo sin introducir los datos nos de Strings vacíos o 0 en vez de Null*/
    public Perro(){
        this.raza = "";
        this.nombre = "";
        this.edad = 0;
        this.color = "";
    }

    /*En este constructor lo que hacemos es copiar a otro objeto, ya que si hacemos una asignacion como cualquier otra variable, nos apuntaría a su sitio en memoria, pero no nos crea una copia real */
    /**
     * @param copia Tenemos que pasarle un objeto de tipo Perro en este caso, para que nos lo duplique y tener otro igual.
     */
    public Perro(Perro copia){
        this.raza = copia.raza;
        this.nombre = copia.nombre;
        this.edad = copia.edad;
        this.color = copia.color;
    }

    // Esta no entra en el ejercicio pero es un ejemplo de acciones que puede tomar.
    public void ladrar() {
        System.out.println("Guau, guau");
    }

    /*Desde Aquí hasta el siguiente comentario creamos los setter y los getters. */
    public void setEdad(int x) {
        this.edad = x;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getRaza() {
        return raza;
    }
    
    public String getColor() {
        return color;
    }
    
    public int getEdad() {
        return edad;
    }
    
    /* Aquí nos creamos el toString() para que cuando lo llamemos desde el programa nos devuelva los datos bien formateados.
    Usamos Override porque toString también lo tiene el padre Object y tenemos que decirle al programa que estamos sobreescribiendo la función.   */
    @Override 
    public String toString(){
        return "El nombre es " + nombre + ", la raza es " + raza + ", el color es " + color + " y tiene " + edad + " años." ;
    }

    /* Aquí comparamos los objetos, en el primer if descartamos que el objeto que le pasamos no sea null, en el segundo if comprobamos que si comparamos un objeto con el mismo (porque somos unos despistados) nos devuelve true, en el tercer if comparamos que ambos objetos sean de la misma clase; si un objeto es diferente al otro devolvemos el false. */
    @Override 
    public boolean equals(Object p){
        if (p == null) return false;
        if (p == this) return true;
        if (!(p.getClass().equals(this.getClass()))) return false;
    
        /*Una vez pasadas todas esas comprobaciones, nos creamos un aux convirtiendo el objeto que nos han dado a Perro (porque buscamos perros, si buscásemos autobuses lo convertiríamos a Autobús) y comparamos dato por dato si las carácterísticas del auxiliar es igual al perro que tenemos creado.*/
        Perro aux = (Perro) p;
        return (aux.nombre.equals(this.nombre) && aux.raza.equals(this.raza)  && aux.color.equals(this.color)  && aux.edad == this.edad);
    }
}