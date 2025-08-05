package LT_TCP;

import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.net.Socket;

public class DataStream1 {
    public static void main(String[] args) throws  Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        socket.setSoTimeout(5000);

        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        String code = "B21DCCN478;TK6ySQmd";
        dos.writeUTF(code);
        dos.flush();

        int received = dis.readInt();
//        int received = 255;
        System.out.println(received);
        String oct = Integer.toOctalString(received);
        String hex = Integer.toHexString(received).toUpperCase();
        System.out.println(oct);
        System.out.println(hex);
        dos.writeUTF(oct);
        dos.flush();
        dos.writeUTF(hex);
        dos.flush();
        socket.close();
    }
}
