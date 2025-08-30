public class Ejercicio_libro {

    public static void main(String[] args) {
        //Crear objetos de la clase libro
        Libro libro = new Libro();

        //Asignar valores a los atributos
        libro.titulo = "Azul";
        libro.autor = "Ruben Darío";
        libro.numeroPaginas = 8;

        //Mostrar datos
        System.out.println(libro.mostrarDatos());
    }
}

