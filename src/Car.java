public class Car {
    private String brand;
    private String imma;
    private String color;
    private String model ;

    public Car(String brand, String imma, String color, String model) {
        this.brand = brand;
        this.imma = imma;
        this.color = color;
        this.model = model;
    }
    public String info() {
        return brand + " " + imma + " " + color + " " + model;
    }
}
