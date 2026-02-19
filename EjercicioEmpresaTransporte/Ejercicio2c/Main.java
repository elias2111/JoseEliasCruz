public class Main {

    public static void main(String[] args) {

        Transport t1 = new Truck(
            new ElectricEngine(),
            new Robot()
        );

        t1.deliver("Bogotá", "Computadores");

        System.out.println("----------------");

        Transport t2 = new Car(
            new CombustionEngine(),
            new Human()
        );

        t2.deliver("Medellín", "Documentos");
    }
}
