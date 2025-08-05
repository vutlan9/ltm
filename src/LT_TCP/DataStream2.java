package LT_TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class DataStream2 {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        socket.setSoTimeout(5000);

        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());

        String code = "B21DCCN478;g55neKfF";
        dos.writeUTF(code);
        dos.flush();

        int a = dis.readInt();
        int b = dis.readInt();

        int sum = a+b;
        int product = a*b;

        dos.writeInt(sum);
        dos.flush();
        dos.writeInt(product);
        dos.flush();

        socket.close();
    }
}
