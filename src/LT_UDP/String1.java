package LT_UDP;
//"The quick brown fox", kết quả là: "EF56GH78;quick,fox,brown,The"
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;

public class String1 {
    public static void main(String[] args) throws  Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String code = ";B21DCCN478;vxwguCi1";
        DatagramPacket dp1 = new DatagramPacket(code.getBytes(), code.length(), address, port);
        socket.send(dp1);

        byte[] buffer = new byte[1024];
        DatagramPacket dp2 = new DatagramPacket(buffer, buffer.length);
        socket.receive(dp2);

        String received = new String(dp2.getData(), 0, dp2.getLength()).trim();
        String[] str = received.split(";");
        String requestId = str[0];
        String data = str[1];

        ArrayList<String> arr = new ArrayList<>();
        String[] words = data.split(" ");
        for(String word:words){
            arr.add(word);
        }
        Collections.sort(arr, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < arr.size(); i++){
            sb.append(arr.get(i));
            if(i != arr.size()-1){
                sb.append(",");
            }
        }
        System.out.println(sb.toString());
        String result = requestId + ";" + sb.toString();
        DatagramPacket dp3 = new DatagramPacket(result.getBytes(), result.length(), address, port);
        socket.send(dp3);

        socket.close();
    }
}
