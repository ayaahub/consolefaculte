public abstract class Personne {
    private  String identifiant;
    private String nom;
    private String prenom ;

    Personne (String identifiant , String nom , String prenom){
        setIdentifiant(identifiant);
        setNom(nom);
        setPrenom(prenom);
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()){
            throw new IllegalArgumentException("nom invalide ");
        }
        this.nom=nom.trim();
    }
    public void setPrenom(String prenom){
        if(prenom == null || prenom.trim().isEmpty()){
            throw new IllegalArgumentException("Prenom invalide ");
        }
        this.prenom=prenom.trim();
    }

    public void setIdentifiant(String identifiant) {
        if(identifiant == null || identifiant.trim().isEmpty()){
            throw new IllegalArgumentException(" identifiant invalide ");
    }
        this.identifiant=identifiant.trim();
    }
    public abstract void afficherinformation();
    public String fichierligne(){
        return identifiant +";" +nom + ";"+prenom +";" ;
    }
    }


