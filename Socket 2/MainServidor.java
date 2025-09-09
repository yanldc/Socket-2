public class MainServidor {
    public static void main(String[] args) {
        ServidorUDP servidor = new ServidorUDP(9876);
        servidor.iniciar();
    }
}
