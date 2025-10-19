public class Cliente {
    private String nombre;
    private String apellido;
    private String pelicula;
    private int entradas;
    private double precio;

    public Cliente(String nombre, String apellido, String pelicula,int entradas,double precio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.pelicula = pelicula;
        this.entradas = entradas;
        this.precio= precio;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getPelicula() {
        return pelicula;
    }
    public void setPelicula(String pelicula) {
        this.pelicula = pelicula;
    }

    public int getEntradas() {
        return entradas;
    }
    public void setEntradas(int entradas) {
        this.entradas = entradas;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Cliente " + "Nombre='" + nombre +", Apellido:" + apellido + ", Pelicula: " + pelicula + ", Entradas: " + entradas + ", Precio: " + precio + '\n';
    }
}
