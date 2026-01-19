import java.util.ArrayList;
import java.util.HashMap;

/**
 * Sprint 14 : identique a DataAndException.java du vrai framework (pur POJO).
 */
public class DataAndException {
    HashMap<String, ArrayList<String>> listeException = new HashMap<>();
    HashMap<String, String> listeValeurs = new HashMap<>();

    public void ajouterValeur(String name, String valeur) {
        listeValeurs.put(name, valeur);
    }
    public void ajouterException(String name, ArrayList<String> exceptions) {
        if (exceptions.size() != 0) {
            listeException.putIfAbsent(name, new ArrayList<>());
            listeException.get(name).addAll(exceptions);
        }
    }
    public HashMap<String, ArrayList<String>> getListeException() { return listeException; }
    public HashMap<String, String> getListeValeurs() { return listeValeurs; }
}
