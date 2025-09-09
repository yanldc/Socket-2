public class MainSensor {
    public static void main(String[] args) {
        // Pode executar vários sensores mudando o nome
        SensorUDP sensor = new SensorUDP("Sensor1", "localhost", 9876);
        sensor.iniciar();
    }
}
