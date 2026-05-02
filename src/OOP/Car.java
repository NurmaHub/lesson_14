package OOP;

public class Car {
    Engine engine;
    Wheel[] wheels;
    String model;

    public Car(Engine engine, String model) {
        this.engine = engine;
        this.model = model;
    }

    public void drive() {
        System.out.println("Модель машины: " + model + " и его мощность двигателя: " + engine.power + " Тип: " + engine.type);
    }

//    public int changeWheel(Wheel newWheel, int position) {
//
//
//    }
}
