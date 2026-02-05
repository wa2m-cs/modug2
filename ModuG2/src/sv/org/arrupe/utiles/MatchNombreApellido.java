
package sv.org.arrupe.utiles;


import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatchNombreApellido {

    public static boolean compareNombreApellido(String texto) {
        if (texto == null) return FALSE;

        texto = texto.trim();

        String expresion = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{2,80}$";
        Pattern pat = Pattern.compile(expresion);
        Matcher mat = pat.matcher(texto);

        return mat.matches() ? TRUE : FALSE;
    }
}
