public class Etudiant extends Personne {
  private String CNE ;
  private String filliere ;
  private int niveau ;
  Etudiant (String nom , String prenom , String identifiant ,String CNE , String filliere , int niveau){
      super (identifiant,nom,prenom);
      this.CNE=CNE.trim();
      this.filliere=filliere.trim();
      this.niveau=niveau;
  }
  Etudiant (String nom , String prenom , String identifiant ,String CNE,String filliere){
      this(identifiant,nom,prenom,CNE,filliere,1);
  }
  public String getCne(){ return CNE ;}
  public String getFilliere(){ return filliere;}
  public int getNiveau(){ return niveau ;}
  public void modifier(String nom, String prenom, String cne,
                         String filiere, int niveau) {
        setNom(nom);
        setPrenom(prenom);
        this.CNE = cne.trim();
        this.filliere = filiere.trim();
        this.niveau = niveau;
  }
  @Override
  public void afficherInformations() {
        System.out.println("ID : " + getIdentifiant()
                + " | " + getNom() + " " + getPrenom()
                + " | CNE : " + CNE + " | Filière : " + filliere
                + " | Niveau : " + niveau);
    }
   @Override
    public String fichierligne() {
        return super.fichierligne() + ";" + CNE + ";" + filliere + ";" + niveau;
    }



}
