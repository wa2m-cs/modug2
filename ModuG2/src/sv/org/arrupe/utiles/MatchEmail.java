
package sv.org.arrupe.utiles;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatchEmail {

    public static boolean compareEmail(String correo) {
        if (correo == null) return FALSE;

        correo = correo.trim();

        // Básico y funcional para tareas: usuario@dominio.com
        String expresion = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pat = Pattern.compile(expresion);
        Matcher mat = pat.matcher(correo);

        return mat.matches() ? TRUE : FALSE;
    }
}
