package functional.function.entities;

public class Car {

    private String model;
    private Double price;

    public Car(String model, Double price) {
        this.model = model;
        this.price = price;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public static String staticUpperCase(Car car) {
        return car.getModel().toUpperCase();
    }

    // Método não estático trabalha com o próprio objeto, então não precisa de parâmetros
    public String nonStaticUpperCase() {
        return model.toUpperCase();
    }

    @Override
    public String toString() {
        return "Car: " + model + " || Price: " + String.format("$%.2f", price);
    }
}
