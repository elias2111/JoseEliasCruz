public abstract class Transport {

    protected Engine engine;
    protected Navigation navigation;

    public Transport(Engine engine, Navigation navigation) {
        this.engine = engine;
        this.navigation = navigation;
    }

    public void start() {
        engine.start();
        navigation.navigate();
    }
}
