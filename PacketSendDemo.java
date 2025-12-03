import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Scanner; // Nambahin import ini

public class PacketSendDemo {
    public static void main(String[] args) {
        System.out.println("Packet Send\n====================");
        String hostname = "localhost";
        System.out.println("Binding to a local port");
        
        // Pake Scanner buat input keyboard
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan pesan yang mau dikirim: ");
        String pesanInput = scanner.nextLine(); // Baca inputan lu

        try (DatagramSocket socket = new DatagramSocket()) {
            System.out.println("Bound to local port " + socket.getLocalPort());
            
            // Create message dari inputan keyboard
            ByteArrayOutputStream bout = new ByteArrayOutputStream();
            PrintStream pout = new PrintStream(bout);
            pout.print(pesanInput); // Masukin pesanInput ke sini
            
            byte[] barray = bout.toByteArray();
            
            DatagramPacket packet = new DatagramPacket(barray, barray.length);
            System.out.println("Looking up hostname " + hostname);
            InetAddress remote_addr = InetAddress.getByName(hostname);
            System.out.println("Hostname resolved as " + remote_addr.getHostAddress());
            
            packet.setAddress(remote_addr);
            packet.setPort(2000); // Pastiin port sama kayak Receiver
            
            socket.send(packet);
            System.out.println("Packet sent!");
            
        } catch (SocketException ex) {
            System.err.println("Error: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }
}