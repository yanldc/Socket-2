import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.HashMap;
import java.util.Map;

public class ServidorUDP {
    private int porta;
    private Map<String, String> leituras;

    public ServidorUDP(int porta) {
        this.porta = porta;
        this.leituras = new HashMap<>();
    }

    public void iniciar() {
        try (DatagramSocket socket = new DatagramSocket(porta)) {
            System.out.println("Servidor iniciado na porta " + porta);

            byte[] buffer = new byte[1024];

            while (true) {
                DatagramPacket pacote = new DatagramPacket(buffer, buffer.length);
                socket.receive(pacote);

                String mensagem = new String(pacote.getData(), 0, pacote.getLength());
                processarMensagem(mensagem);
                exibirLeituras();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void processarMensagem(String mensagem) {
        String[] partes = mensagem.split(":");
        if (partes.length == 2) {
            String sensor = partes[0].trim();
            String leitura = partes[1].trim();
            leituras.put(sensor, leitura);
        }
    }

    private void exibirLeituras() {
        System.out.println("=== Leituras atuais dos sensores ===");
        for (Map.Entry<String, String> entry : leituras.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("====================================");
    }
}
