
package sv.org.arrupe.utiles;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;

public class MatchAge {

   public static boolean compareAge(int edad) {
        // Rango típico (ajustalo si tu guía pide otro)
        if (edad >= 1 && edad <= 100) {
            return TRUE;
        }
        return FALSE;
    }
}

