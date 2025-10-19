public class Pelicula {
    private String nombre;
    private int capacidad;
    private double precio;
    private int vendidas;

    public Pelicula(String nombre, double precio) {
        this.nombre = nombre;
        this.capacidad = 23;
        this.precio = precio;
        this.vendidas = 0;
    }

    public boolean venderEntradas(int cantidad){
        if(cantidad<=(capacidad-vendidas)){
            vendidas += cantidad;
            return true;
        } return false;
    }

    public int disponibles (){
        return capacidad - vendidas;
    }

    public double getRecaudo(){
        return vendidas*precio;
    }


}
