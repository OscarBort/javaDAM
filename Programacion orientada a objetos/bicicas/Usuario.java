public class Usuario{
    private int id_usuario;
    private String nombre;
    private String apellidos;
    private String dni;
    private String telefono;
    private String correo;
    private EstadoUsuario estado;

    public Usuario (int id, String nombre, String apellidos, String dni, String telefono, String correo, EstadoUsuario estado){
        this.id_usuario = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.estado = estado;
    }

    public Usuario (int id, String nombre, String apellidos, String dni, String telefono, String correo){
        this.id_usuario = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.estado = EstadoUsuario.ACTIVO;
    }

    public Usuario(){
        this.id_usuario = -1;
        this.nombre = "";
        this.apellidos = "";
        this.dni = "";
        this.telefono = "";
        this.correo = "";
        this.estado = EstadoUsuario.ACTIVO;
    }

    public Usuario(Usuario copia){
        this.id_usuario = copia.id_usuario;
        this.nombre = copia.nombre;
        this.apellidos = copia.apellidos;
        this.dni = copia.dni;
        this.telefono = copia.telefono;
        this.correo = copia.correo;
        this.estado = copia.estado;
    }

    public int getId_usuario() {
        return id_usuario;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellidos() {
        return apellidos;
    }
    public String getDni() {
        return dni;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getCorreo() {
        return correo;
    }
    public EstadoUsuario getEstado() {
        return estado;
    }
    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public void setEstado(EstadoUsuario estado) {
        this.estado = estado;
    }

    @Override 
    public String toString(){
        return  "\nID usuario: \t" + id_usuario +
                "\nNombre: \t" + nombre +
                "\nApellidos: \t" + apellidos +
                "\nDNI: \t\t" + dni +
                "\nTelefono: \t" + telefono +
                "\nCorreo: \t" + correo +
                "\nEstado: \t" + estado;
    }

    @Override 
    public boolean equals(Object c){
        if (c == null) return false;
        if (this == c) return true;
        if (!(this.getClass().equals(c.getClass()))) return false;
        Usuario aux = (Usuario) c;
        return (this.id_usuario == aux.id_usuario);
    }

    public static void main(String[] args) {
        Usuario Oscar = new Usuario(1, "Oscar", "Bort Mora", "20491729V", "717772316", "obm_oscar@hotmail.com", EstadoUsuario.ACTIVO);
        Usuario Pepe = new Usuario(2, "Pepe", "Navarro", "147852369Q", "145236987", "pepe@navarro.com", EstadoUsuario.INACTIVO);
        Usuario copia = new Usuario(Oscar);

        System.out.println(Oscar);

        System.out.println(Pepe);

        System.out.println(Oscar.equals(copia));

        System.out.println(Oscar.equals(Pepe));
    }
}