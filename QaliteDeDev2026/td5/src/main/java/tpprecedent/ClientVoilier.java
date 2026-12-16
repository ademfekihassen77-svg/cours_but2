public static void main() {
    Voilier voilier1 = new Monocoque("l'insubmersible",new RouteDesAlizes());
    Voilier voilier2 = new Monocoque("le submersible",new RouteDesAlizes());
    Voilier voilier3 = new Multicoque("titanic",new RouteOrthodromie());

    System.out.println(voilier1);
    voilier1.appliquerSuivreoute();

    voilier1.setSuivreRoute(new RouteOrthodromie());
    voilier1.appliquerSuivreoute();




}
