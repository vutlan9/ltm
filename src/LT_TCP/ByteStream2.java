package LT_TCP;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import static java.lang.Math.sqrt;

public class ByteStream2 {
    static boolean snt(int n) {
        if (n < 2)
            return false;
        int count = 0;
        for (int i = 2; i <= sqrt(n); i++) {
            if (n % i == 0) {
                count++;
            }
        }
        if (count == 0) {
            return true;
        } else return false;
    }

    public static void main(String[] args) throws Exception {
        Socket socket = null;
        socket = new Socket("203.162.10.109", 2206);
        socket.setSoTimeout(5000);

        InputStream is = socket.getInputStream();
        OutputStream os = socket.getOutputStream();

        String code = "B21DCCN478;eu6XRGS7";
        os.write(code.getBytes());
        os.flush();

        byte[] buffer = new byte[1024];
        int bytesRead = is.read(buffer);
        String received = new String(buffer, 0, bytesRead);

        String[] numbers = received.split(",");
        int sum = 0;
        for (String num : numbers) {
            if (snt(Integer.parseInt(num))) {
                sum += Integer.parseInt(num);
            }
        }
        os.write(String.valueOf(sum).getBytes());
        os.flush();

        socket.close();
    }
}
