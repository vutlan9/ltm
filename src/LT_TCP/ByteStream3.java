package LT_TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.*;

public class ByteStream3 {
    public static void main(String[] args) throws Exception {
        Socket socket = null;
        socket = new Socket("203.162.10.109", 2206);
        socket.setSoTimeout(5000);

        InputStream is = socket.getInputStream();
        OutputStream os = socket.getOutputStream();

        String code = "B21DCCN478;A5euOrnq";
        os.write(code.getBytes());
        os.flush();

        byte[] buffer = new byte[1024];
        int bytesRead = is.read(buffer);
        String received = new String(buffer, 0, bytesRead);

        String[] numbers = received.split(",");
        //Tìm tổng cặp gần nhất gấp đôi tbc
        List<Integer> list = new ArrayList<>();
        for (String num : numbers) {
            list.add(Integer.parseInt(num));
        }
        double avg = list.stream().mapToInt(i -> i).average().orElse(0);
        double target = avg*2;

        int bestNum1 = 0;
        int bestNum2 = 0;

        double min = Double.MAX_VALUE;

        //tìm cặp gần nhất
        for(int i = 0; i < list.size(); i++){
            for(int j = i+1; j < list.size(); j++){
                int sum = list.get(i) + list.get(j);
                double diff = abs(sum - target);
                if(diff < min){
                    min = diff;
                    bestNum1 = min(list.get(i), list.get(j));
                    bestNum2 = max(list.get(i), list.get(j));
                }
            }
        }
        String result = bestNum1 + "," + bestNum2;
        os.write(result.getBytes());
        os.flush();

        socket.close();
    }
}
