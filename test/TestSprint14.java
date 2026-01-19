import java.lang.reflect.Field;

public class TestSprint14 {
    public static class Emp {
        @Required String nom;
        @Numeric String age;
        @Email String email;
    }

    public static void main(String[] args) throws Exception {
        DataAndException dataException = new DataAndException();

        // Simule un formulaire soumis avec nom vide et email invalide (comme ton vrai test)
        java.util.HashMap<String, String> valeursSoumises = new java.util.HashMap<>();
        valeursSoumises.put("nom", "");
        valeursSoumises.put("age", "23");
        valeursSoumises.put("email", "pas-un-email");

        for (Field champ : Emp.class.getDeclaredFields()) {
            String valeur = valeursSoumises.get(champ.getName());
            dataException.ajouterValeur(champ.getName(), valeur);
            Validateur.verifier(champ, valeur, champ.getName(), dataException);
        }

        System.out.println("Attributs qui seraient envoyes a la JSP :");
        Validateur.construireAttributsVue(dataException);

        System.out.println("\nNombre de champs en erreur : " + dataException.getListeException().size());
    }
}
