public class Truck extends Vehicule{
    public Truck(String brand, String imma, String color, String model, int wheelNb, int doors) {
        super(brand, imma, color, model, wheelNb, doors);
    }
    public String moveForward() {
        return "Truck move Forward";
    }
    public String moveBack() {
        return "Truck move Back";
    }
    public String moveLeft() {
        return "Truck move Left";
    }
    public String moveRight() {
        return "Truck move Right";
    }
    public String honk() {
        return "tuuuuummummumuumumumuuuuuuuut-tut-truck";
    }
    public String gaz() {
        return 99 + "L";
    }
    public String allMethods() {
        return moveForward()+ "\n" + moveBack()+ "\n" + moveLeft()+ "\n" + moveRight()+ "\n" + honk()+ "\n" + gaz()+ "\n";
    }
}
