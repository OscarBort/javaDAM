public class TipoAbonos {
    private int id_tipo;
    private String nombre;
    private int duracion;
    private double precio;
    private String comentario;

    public TipoAbonos (int id, String nombre, int duracion, double precio, String comentario){
        this.id_tipo = id;
        this.nombre = nombre;
        this.duracion = duracion;
        this.precio = precio;
        this.comentario = comentario;
    }

    public TipoAbonos (int id, String nombre, int duracion, double precio){
        this.id_tipo = id;
        this.nombre = nombre;
        this.duracion = duracion;
        this.precio = precio;
    }

    public TipoAbonos (){
        this.id_tipo = -1;
        this.nombre = "";
        this.duracion = 0;
        this.precio = 0.0;
    }

    public TipoAbonos (TipoAbonos copia){
        this.id_tipo = copia.id_tipo;
        this.nombre = copia.nombre;
        this.duracion = copia.duracion;
        this.precio = copia.precio;
        this.comentario = copia.comentario;
    }

    public int getId_tipo() {
        return id_tipo;
    }
    public String getNombre() {
        return nombre;
    }
    public int getDuracion() {
        return duracion;
    }
    public double getPrecio() {
        return precio;
    }
    public String getComentario() {
        return comentario;
    }
    public void setId_tipo(int id_tipo) {
        this.id_tipo = id_tipo;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override 
    public String toString(){
        if (comentario.equals("")) return "El abono con ID " + id_tipo + " tiene el nombre " + nombre + " dura " + duracion + " días y cuesta " + precio;
        else return "El abono con ID " + id_tipo + " tiene el nombre " + nombre + " dura " + duracion + " días y cuesta " + precio + "\n" +
        "Comentario: " + comentario;
    }

    @Override 
    public boolean equals(Object c){
        if (c == null) return false;
        if (c == this) return true;
        if (!(c.getClass().equals(this.getClass()))) return false;
        TipoAbonos aux = (TipoAbonos) c;
        return (aux.id_tipo == this.id_tipo);
    }
}
