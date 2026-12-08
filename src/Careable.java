public interface Careable {
    double MAX_FEED = 10.0;

    void feed(double kg) throws InvalidDataException;
    void vaccinate();
}
