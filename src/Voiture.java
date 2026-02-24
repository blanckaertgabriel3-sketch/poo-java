public class Voiture extends Vehicule{
    public Voiture(String brand, String imma, String color, String model, int wheelNb, int doors) {
        super(brand, imma, color, model, wheelNb, doors);
    }
    public String moveForward() {
        return "Voiture move Forward";
    }
    public String moveBack() {
        return "Voiture move Back";
    }
    public String moveLeft() {
        return "Voiture move Left";
    }
    public String moveRight() {
        return "Voiture move Right";
    }

    public String honk() {
        return "tuuuuuuuuuuuut-tut-voiture";
    }
    public String gaz() {
        return 27 + "L";
    }
    public String allMethods() {
        return moveForward()+ "\n" + moveBack()+ "\n" + moveLeft()+ "\n" + moveRight()+ "\n" + honk()+ "\n" + gaz()+ "\n";
    }
}
