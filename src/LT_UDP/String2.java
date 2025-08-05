package LT_UDP;
//dau in hoa, con lai in thg
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class String2 {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String code = ";B21DCCN478;aBI07owA";
        DatagramPacket dp1 = new DatagramPacket(code.getBytes(), code.length(), address, port);
        socket.send(dp1);

        byte[] buffer = new byte[1024];
        DatagramPacket dp2 = new DatagramPacket(buffer, buffer.length);
        socket.receive(dp2);

        String received = new String(dp2.getData(), 0, dp2.getLength()).trim();
        String[] str = received.split(";");
        String requestId = str[0];
        String data = str[1];
       String[] words = data.toLowerCase().split(" ");
        StringBuilder sb = new StringBuilder();
        for(String word:words){
            if(word.length() > 0){
                sb.append(Character.toUpperCase(word.charAt(0)));
                if(word.length() > 1){
                    sb.append(word.substring(1));
                }
            }
            sb.append(" ");
        }
        String result = requestId + ";" + sb.toString();
        DatagramPacket dp3 = new DatagramPacket(result.getBytes(), result.length(), address, port);
        socket.send(dp3);

        socket.close();
    }
}
