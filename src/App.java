public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        //part 1
        Livre livre = new Livre();
        System.out.println("attribut privé titre avant: " + livre.getTitre());
        livre.setTitre("toto");
        System.out.println("attribut privé titre après: " + livre.getTitre());
        //part2
        System.out.println("attribut public âge avant: " + livre.age);
        livre.age = 70;
        System.out.println("attribut public âge après: " + livre.age);
        //part3
        Chien chien = new Chien("ratatouille");
        Chien chien2 = new Chien("mlfjqm");
        System.out.println("sous Class chien: " + chien.nom);
        System.out.println("sous Class chien: " + chien2.nom);
        //part4
        Compte compte = new Compte();
        Compte compte1 = new Compte();
        Compte compte2 = new Compte();
        Compte compte3 = new Compte();
        System.out.println("nombre de comptes: " + Compte.nombreDeComptes);
        //part5
        Car carA = new Car("honda", "010.0120.3203", "red", "ubundu");
        System.out.println(carA.info());
    }
}
