public class abono {
    private int id_abono;
    private Usuario usuario;
    private TipoAbonos tipo;
    private double precio;

    public abono (int id_abono, Usuario usuario, TipoAbonos tipo, double precio){
        this.id_abono = id_abono;
        this.usuario = usuario;
        this.tipo = tipo;
        this.precio = precio;
    }

    public abono (){
        this.id_abono = -1;
        this.usuario = null;
        this.tipo = null;
        this.precio = 0;
    }

    public abono (abono copia){
        this.id_abono = copia.id_abono;
        this.usuario = copia.usuario;
        this.tipo = copia.tipo;
        this.precio = copia.precio;
    }

    public Usuario getUsuario() {
        return usuario;
    }
    public int getId_abono() {
        return id_abono;
    }
    public TipoAbonos getTipo() {
        return tipo;
    }
    public double getPrecio() {
        return precio;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    public void setId_abono(int id_abono) {
        this.id_abono = id_abono;
    }
    public void setTipo(TipoAbonos tipo) {
        this.tipo = tipo;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override 
    public String toString(){
        return "El abono con id " + id_abono + " corresponde a:\n" +
                "------------------------------------\n" +
                "Nombre: " + usuario.getNombre() +
                "\nApellidos: " + usuario.getApellidos() +
                "\nTipo de abono: " + tipo.getNombre() +
                "\nPrecio: " + precio;
    }

    @Override 
    public boolean equals(Object c){
        if (c == null) return false;
        if (c == this) return true;
        if (!(c.getClass().equals(this.getClass()))) return false;
        abono aux = (abono) c;
        return (aux.id_abono == this.id_abono);
    }


    public static void main(String[] args) {
        // 1. Creamos los objetos EstadoUsuario (ajusta según tu enum o clase EstadoUsuario)
        // Si EstadoUsuario es un enum, usa por ejemplo: EstadoUsuario.ACTIVO
        // Si es una clase con constructor: new EstadoUsuario(1, "Activo")
        EstadoUsuario activo = EstadoUsuario.ACTIVO; 
        EstadoUsuario inactivo = EstadoUsuario.INACTIVO;

        // 2. Creamos dos Usuarios de prueba
        Usuario Laura = new Usuario(1, "Laura", "Gómez Pérez", "12345678A", "600112233", "laura@email.com", activo);
        Usuario Carlos = new Usuario(2, "Carlos", "Ruiz Martínez", "87654321B", "600445566", "carlos@email.com", inactivo);

        // 3. Creamos dos Tipos de Abono de prueba
        TipoAbonos Anual = new TipoAbonos(1, "Anual", 365, 30.0, "Uso ilimitado todo el año");
        TipoAbonos Mensual = new TipoAbonos(2, "Mensual", 30, 8.50, "Válido durante 30 días");

        // 4. Creamos los Abonos pasando los objetos anteriores
        // (Revisa que el orden de parámetros coincida con tu constructor de abono)
        abono a1 = new abono(101, Laura, Anual, Anual.getPrecio());
        abono a2 = new abono(102, Carlos, Mensual, 8.50);

        // 5. Imprimimos por consola para verificar el toString()
        System.out.println(a1);
        System.out.println(); // Línea en blanco separadora
        System.out.println(a2);
    }
}
