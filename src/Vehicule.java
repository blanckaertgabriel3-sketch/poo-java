public class Vehicule {
    private String brand;
    private String imma;
    private String color;
    private String model ;
    private int wheelNb;
    private int doors;

    public Vehicule(String brand, String imma, String color, String model, int wheelNb, int doors) {
        this.brand = brand;
        this.imma = imma;
        this.color = color;
        this.model = model;
        this.wheelNb = wheelNb;
        this.doors = doors;
    }
    public String info() {
        return brand + " " + imma + " " + color + " " + model + " " + wheelNb + " " + doors;
    }
}
