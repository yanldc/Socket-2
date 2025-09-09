import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

public class SensorUDP {
    private String nomeSensor;
    private String servidor;
    private int porta;

    public SensorUDP(String nomeSensor, String servidor, int porta) {
        this.nomeSensor = nomeSensor;
        this.servidor = servidor;
        this.porta = porta;
    }

    public void iniciar() {
        Random random = new Random();

        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress endereco = InetAddress.getByName(servidor);

            while (true) {
                double temperatura = 20 + random.nextDouble() * 10;
                int umidade = 40 + random.nextInt(20);
                String leitura = String.format("%.1f°C | %d%%RH", temperatura, umidade);

                String mensagem = nomeSensor + ": " + leitura;
                byte[] buffer = mensagem.getBytes();

                DatagramPacket pacote = new DatagramPacket(buffer, buffer.length, endereco, porta);
                socket.send(pacote);

                System.out.println(nomeSensor + " enviou -> " + leitura);

                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
