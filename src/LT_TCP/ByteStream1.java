package LT_TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ByteStream1 {
    public static void main(String[] args) throws Exception {
        Socket socket = null;
        socket = new Socket("203.162.10.109", 2206);
        socket.setSoTimeout(5000);

        InputStream is = socket.getInputStream();
        OutputStream os = socket.getOutputStream();

        String code = "B21DCCN478;unXkvsxv";
        os.write(code.getBytes());
        os.flush();

        byte[] buffer = new byte[1024];
        int bytesRead = is.read(buffer);
        String received = new String(buffer, 0, bytesRead);

        String[] numbers = received.split("\\|");
        int sum = 0;
        for (String num : numbers) {
            sum += Integer.parseInt(num.trim());
        }
        os.write(String.valueOf(sum).getBytes());
        os.flush();

        socket.close();
    }
}
