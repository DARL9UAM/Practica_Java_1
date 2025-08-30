public class Libro {
    //atributo titulo, autor y num de página
     String titulo;
     String autor;
     int numeroPaginas;

    //metodos para mostrar datos
    public String mostrarDatos(){
        return "Titulo:" + titulo + ", " + "Autor: " + autor + ", " + "Num de página: " + numeroPaginas;
    }
}
