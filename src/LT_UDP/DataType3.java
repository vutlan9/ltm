package LT_UDP;

import javax.xml.crypto.Data;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;

public class DataType3 {
    public static void main(String[] args) throws  Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String code = ";B21DCCN478;UiYQUKFs";
        DatagramPacket dp1 = new DatagramPacket(code.getBytes(), code.length(),  address, port);
        socket.send(dp1);

        byte[] buffer = new byte[1024];
        DatagramPacket dp2 = new DatagramPacket(buffer, buffer.length);
        socket.receive(dp2);

        String received = new String(dp2.getData(), 0, dp2.getLength()).trim();
        String[] str = received.split(";");
        String requestId = str[0];
        String data = str[1];

        String[] numbers = data.split(",");
        ArrayList<Integer> arr = new ArrayList<>();
        for(String num:numbers){
            arr.add(Integer.parseInt(num));
        }
        Collections.sort(arr);
        int secondMin = arr.get(1);
        int secondMax = arr.get(arr.size()-2);
        String result = requestId + ";" + secondMax + "," + secondMin;

        DatagramPacket dp3 = new DatagramPacket(result.getBytes(), result.length(), address, port);
        socket.send(dp3);

        socket.close();
    }
}
