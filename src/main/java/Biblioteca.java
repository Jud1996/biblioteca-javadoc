/*
@author Judith
@version 1.0
@since 27/04/26
*/
public class Biblioteca {
    private String nombre; //Nombre biblioteca
    private String ciudad; //Ciudad donde se encuentra
    private int capacidad; //Capacidad de la biblioteca
    private int librosActuales; //Los libros que tiene


    public Biblioteca(String nombre, String ciudad, int capacidad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
        this.librosActuales = 0;
    }
/*@param cantidad
* devuelve si es menor o igual a 0 da falso, si supera la capacidad devuelve falso,
* @return si la cantidad de libros es igual a la cantidad entonces devuelve verdadero*/
    public boolean agregarLibro(int cantidad) { //añade libro
        if (cantidad <= 0) {//si es menor o igual a 0 da falso
            return false;
        }
        if (librosActuales + cantidad > capacidad) { //si supera la capacidad devuelve falso
            return false;
        }
        librosActuales += cantidad; //si la cantidad de libros es igual a la cantidad entonces devuelve verdadero
        return true;
    }
    /*@param cantidad
     * @return cantidad menor o igual que 0 o cantidad mayor que los libros que hay falso */
    public boolean retirarLibro(int cantidad) { // retirar libro
        if (cantidad <= 0 || cantidad > librosActuales) { //cantidad menor o igual que 0 o cantidad mayor que los libros que hay falso
            return false;
        }
        librosActuales -= cantidad; //si los libros coincide con la cantidad verdadero
        return true;
    }
/*@param espacio
* @return espacio menos los libros que hay*/
    public int getEspacioDisponible() {//espacio que hay
        return capacidad - librosActuales; //capacidad menos los libros
    }
    /*@param ocupacion
     * @return  porcentaje es los libros x 100 entre la capacidad*/
    public double getPorcentajeOcupacion() { //ocupacion
        if (capacidad == 0) return 0.0; //si es 0 devuelve 0
        return (librosActuales * 100.0) / capacidad; //el porcentaje es los libros x 100 entre la capacidad
    }
    /*
     * @return  los libros actuales serán mayor o igual que la capacidad*/
    public boolean estaLlena() { //si la biblioteca esta llena
        return librosActuales >= capacidad; //los libros actuales serán mayor o igual que la capacidad
    }

    public String getNombre()        { return nombre; } //obten el nombre
    public String getCiudad()        { return ciudad; } //obten la ciudad
    public int getCapacidad()        { return capacidad; } //obten la capacidad
    public int getLibrosActuales()   { return librosActuales; } //obten los libros que hay

/*@return cadena de texto con nombre, ciudad, libros y capacidad*/
    @Override
    public String toString() { //cadena de texto que devuelve
        return nombre + " (" + ciudad + ") - " + librosActuales + "/" + capacidad + " libros";
    }
}

