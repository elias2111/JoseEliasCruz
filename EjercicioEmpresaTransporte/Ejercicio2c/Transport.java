public abstract class Transport {

    protected Engine engine;
    protected Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        System.out.println("Destino: " + destination);
        System.out.println("Carga: " + cargo);

        engine.move();
        driver.navigate();

        System.out.println("Entrega realizada");
    }
}
