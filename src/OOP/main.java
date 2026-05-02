package OOP;

public class main {
    public static void main(String[] args) {
        Engine engine = new Engine(150,"бензиновый");
        Car car = new Car(engine, "BMW");
        car.drive();
    }
}
