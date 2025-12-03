import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class SimplePacketReceive {
    public static void main(String[] args) throws IOException {
        // Buka port 2000 buat nerima data
        DatagramSocket socket = new DatagramSocket(2000);
        
        System.out.println("Menunggu paket di port 2000..."); // Gue tambahin biar tau program lagi jalan

        // Siapin wadah (buffer) buat nampung data masuk (maks 256 byte)
        DatagramPacket packet = new DatagramPacket(new byte[256], 256);
        
        // Terima paket (program bakal diem di sini sampe ada yang ngirim)
        socket.receive(packet);
        
        // Ubah data byte jadi String biar bisa dibaca
        String message = new String(packet.getData(), 0, packet.getLength());
        System.out.println("Pesan diterima: " + message);
        
        // Jangan lupa tutup socket kalau udah kelar (optional tapi good practice)
        socket.close();
    }
}