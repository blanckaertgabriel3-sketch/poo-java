public class Bike extends Vehicule{
    public Bike(String brand, String imma, String color, String model, int wheelNb, int doors) {
        super(brand, imma, color, model, wheelNb, doors);
    }
    public String moveForward() {
        return "Bike move Forward";
    }
    public String moveBack() {
        return "Bike move Back";
    }
    public String moveLeft() {
        return "Bike move Left";
    }
    public String moveRight() {
        return "Bike move Right";
    }
    public String honk() {
        return "tu-tut-bike";
    }
    public String gaz() {
        return 7 + "L";
    }
    public String allMethods() {
        return moveForward()+ "\n" + moveBack()+ "\n" + moveLeft()+ "\n" + moveRight()+ "\n" + honk()+ "\n" + gaz()+ "\n";
    }
}
