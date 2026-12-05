package cl.gestionemergencia.util;

public class ValidarRut {

    // Revisa si un RUT chileno es válido (acepta con o sin puntos y guion)
    public static boolean esValido(String rut) {
        if (rut == null) return false;

        String limpio = rut.replace(".", "").replace("-", "").trim().toUpperCase();

        // Debe tener 7 u 8 números y al final un número o una K
        if (!limpio.matches("\\d{7,8}[0-9K]")) return false;

        // Separamos el número del dígito verificador
        String cuerpo = limpio.substring(0, limpio.length() - 1);
        char dv = limpio.charAt(limpio.length() - 1);

        // Es válido si el dígito calculado coincide con el ingresado
        return calcularDv(cuerpo) == dv;
    }

    private static char calcularDv(String cuerpo) {
        int suma = 0;
        int factor = 2;

        // De derecha a izquierda se multiplica por 2, 3, 4, 5, 6, 7 y vuelve a 2
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * factor;
            factor = (factor == 7) ? 2 : factor + 1;
        }

        int resultado = 11 - (suma % 11);
        if (resultado == 11) return '0';
        if (resultado == 10) return 'K';
        return (char) ('0' + resultado);
    }
}