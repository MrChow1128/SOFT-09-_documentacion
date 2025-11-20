public class miArchivo {

    public static void main(String[] args) {
        System.out.println("¡Hola, mundo!");
        saludar("nombre");
        sumar(5, 3);
    }

    public static void saludar(String nombre) {
        System.out.println("Hola, " + nombre + ". ¡Bienvenida al laboratorio de Git y GitHub!");
    }

    public static void sumar(int a, int b) { 
        int resultado = a + b;
        System.out.println("La suma de " + a + " + " + b + " es: " + resultado);
    }
}
