class Personnel{
  
  protected int id;
  protected String nom;
  protected double salaire_Base;
  
  public Personnel(int id,String nom,double salaire_Base){
    
    this.id=id;
    this.nom=nom;
    this.salaire_Base=salaire_Base;
    
  }
  
  public int getId(){
    
    return id;
  }
  
  public void setId(int id){
    this.id=id;
    
  }
  
  public String getNom(){
    
    return nom;
  }
  
  public void setNom(String nom){
    this.nom=nom;
    
  }
  
  public double getSalaire_Base(){
    
    return salaire_Base;
  }
  
  public void setId(double salaire_Base){
    this.salaire_Base=salaire_Base;
    
  }
  
  public double calcul_Salaire(){
    
    return salaire_Base;
    
  }
  
}

 class Enseignant extends Personnel {
  
  private String specialite;
  private int nbre_heure_de_cours;
  
  public Enseignant (int id,String nom,double salaire_Base,String specialite,int nbre_heure_de_cours){
    
    super(id,nom,salaire_Base);
    this.specialite=specialite;
    this.nbre_heure_de_cours=nbre_heure_de_cours;
    
  }
  
  @Override
  
  public double calcul_Salaire(){
    
    return salaire_Base+(nbre_heure_de_cours*2000);
    
  }
  
  
}

class AgentAdministratif extends Personnel{
  
 private String service;
 private double prime;
 
  public AgentAdministratif(int id,String nom,double salaire_Base,String service,double prime){
   
   super(id,nom,salaire_Base);
   this.service=service ;
   this.prime=prime;
   
 }
    @Override
  public double calcul_Salaire(){
    
    return salaire_Base+prime;
  }
  
  
  
}





public class Main {
  public static void main(String[] args) {
    
    Personnel[] tab=new Personnel[3];
    
    tab[0]= new Enseignant (017,"MOUSSE",210000,"Informatique",50);
    
    tab[1]= new Enseignant (313,"ADEKAMBI",150000,"Econométrie",60);
    
    tab[2]= new AgentAdministratif (037,"GBAYOU",124500,"Tirage de fiche de préinscription",25000);
    
    affiche_Salaires(tab);
    
    Personnel p=personnel_Le_Mieux_Paye(tab);
    
    System.out.println("Le personnel le mieux payé est "+p.getNom()
    +" avec un salaire de "+p.calcul_Salaire()+" FCFA");
  }
  
  
  public static void affiche_Salaires(Personnel[] tab){
    
    for(Personnel p : tab){
      
      System.out.println(p.getNom()+" / Salaire: "+p.calcul_Salaire()+" FCFA");
      
      
    }
    
  }
  
  public static Personnel personnel_Le_Mieux_Paye(Personnel[] tab) {
        Personnel max = tab[0];

        for (Personnel p : tab) {
            if (p.calcul_Salaire() > max.calcul_Salaire()) {
                max = p;
            }
        }
        return max;
    }
}
  
  
  

