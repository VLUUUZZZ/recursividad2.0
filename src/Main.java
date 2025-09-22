public class Main {

    public static void invertir(String str) {
        if (str.isEmpty()) {
            return;
        }

        System.out.print(str.charAt(str.length() - 1));

        invertir(str.substring(0, str.length() - 1));
    }

    public static void main(String[] args) {
        String cadena = "Gonzalez Victor";
        System.out.println("CADENA 10000% ORIGINAL: " + cadena);
        System.out.print("Cadena invertida: ");
        invertir(cadena);
    }
}
