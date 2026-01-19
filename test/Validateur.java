import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Sprint 14 : reproduit Outil.checkTypeAttribut() + Outil.setErreurAndException()
 * du vrai framework. Prefixes "default_" et "error_" documentes dans le README
 * du projet test-framework.
 */
public class Validateur {
    public static void verifier(Field attribut, String valeur, String nomParam, DataAndException dataException) {
        ArrayList<String> erreurs = new ArrayList<>();

        if (attribut.isAnnotationPresent(Required.class) && valeur.trim().isEmpty()) {
            erreurs.add("L'attribut " + attribut.getName() + " ne doit pas etre null");
        }
        if (attribut.isAnnotationPresent(Numeric.class)) {
            try { Double.parseDouble(valeur); }
            catch (Exception e) { erreurs.add("La valeur doit etre numerique pour " + attribut.getName()); }
        }
        if (attribut.isAnnotationPresent(Email.class)) {
            if (!valeur.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
                erreurs.add("Email invalide pour l'attribut " + attribut.getName());
            }
        }
        if (attribut.isAnnotationPresent(Date.class)) {
            try { LocalDate.parse(valeur); }
            catch (Exception e) { erreurs.add("Date invalide sur l'attribut " + attribut.getName()); }
        }
        dataException.ajouterException(nomParam, erreurs);
    }

    // Simule req.setAttribute("error_"+key, ...) et req.setAttribute("default_"+key, ...)
    public static void construireAttributsVue(DataAndException dataException) {
        for (String key : dataException.getListeException().keySet()) {
            StringBuilder chaine = new StringBuilder();
            for (String e : dataException.getListeException().get(key)) chaine.append(e).append(";");
            System.out.println("  error_" + key + " = " + chaine);
        }
        for (String key : dataException.getListeValeurs().keySet()) {
            System.out.println("  default_" + key + " = " + dataException.getListeValeurs().get(key));
        }
    }
}
