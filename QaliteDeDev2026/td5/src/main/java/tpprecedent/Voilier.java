package tpprecedent;

public abstract class  Voilier {
    private String nom ;
    private SuivreRoute suivreRoute ;

    public Voilier (String nom, SuivreRoute suivreRoute){
        this.nom = nom;
        this.suivreRoute = suivreRoute;

    }


    public void setSuivreRoute(SuivreRoute suivreRoute){
        this.suivreRoute = suivreRoute;
    }

    public void appliquerSuivreoute(){
        this.suivreRoute.suivreRoute();

    }

    public String toString() {
        return "nom : "+nom +" route : "+ suivreRoute;
    }


}


