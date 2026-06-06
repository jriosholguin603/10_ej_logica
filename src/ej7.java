public class ej7 {
    public static void mostrarLongitud() {
        int[] numeros = {10, 20, 30, 40, 50};

            System.out.println("Longitud del arreglo: " + numeros.length);
    }

    public static void recorrerConForClasico() {
         String[] peliculas = {
          "Matrix",
          "Interstellar",
          "Avatar",
          "Titanic",
          "Inception"
    };

        for (String pelicula : peliculas) {
            System.out.println(pelicula);
        }
    }

    public static void recorrerConForEach() {
        String[] peliculas = {
          "Matrix",
          "Interstellar",
          "Avatar",
          "Titanic",
          "Inception"
    };

    for (String pelicula : peliculas) {
        System.out.println(pelicula);
    }
    }
}
