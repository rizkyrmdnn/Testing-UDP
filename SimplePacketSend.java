import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

public class SimplePacketSend {
    public static void main(String[] args) throws SocketException, UnknownHostException, IOException {
        // Bikin socket buat ngirim (port otomatis dipilih random sama OS)
        DatagramSocket socket = new DatagramSocket();
        
        // Pesan yang mau dikirim
        String message = "Assalamu'alaikum";
        
        // Bungkus pesan ke dalam DatagramPacket
        // Dikirim ke localhost (komputer sendiri) di port 2000
        DatagramPacket packet = new DatagramPacket(
            message.getBytes(),
            message.length(),
            InetAddress.getLocalHost(),
            2000
        );
        
        // Kirim paketnya
        socket.send(packet);
        System.out.println("Pesan terkirim!");
        
        // Tutup socket
        socket.close();
    }
}