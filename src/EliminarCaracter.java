public class EliminarCaracter {

    public static String eliminarChar(String str, char c) {

        if (str.isEmpty()) {
            return "";
        }
        char primer = str.charAt(0);

        if (primer == c) {
            return eliminarChar(str.substring(1), c);
        } else {
            return primer + eliminarChar(str.substring(1), c);
        }
    }

    public static void main(String[] args) {
        String texto = "Estructura";
        char eliminar = 'a';

        String resultado = eliminarChar(texto, eliminar);

        System.out.println("Cadena original: " + texto);
        System.out.println("Caracter a eliminar: " + eliminar);
        System.out.println("Resultado: " + resultado);
    }
}
