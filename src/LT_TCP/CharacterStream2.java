package LT_TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.Buffer;

public class CharacterStream2 {
    static String encodeRLE(String str){
        if(str.isEmpty())
            return "";

        StringBuilder sb = new StringBuilder();
        char c = str.charAt(0);
        int count = 1;

        for(int i = 1; i < str.length(); i++){
            char cc = str.charAt(i);
            if(cc == c) {
                count++;
            }
            else {
                sb.append(c);
                if(count > 1)
                    sb.append(count);
                c = cc;
                count = 1;
            }
        }
        sb.append(c);
        if(count > 1)
            sb.append(count);

        return sb.toString();
    }
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2208);
        socket.setSoTimeout(5000);

        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        String code = "B21DCCN478;UNPOQIWm";
        bw.write(code);
        bw.newLine();
        bw.flush();

        String received = br.readLine();
        String[] words = received.split(" ");

        StringBuilder sb = new StringBuilder();
        for(String word:words){
            sb.append(new StringBuilder(word).reverse().append(" "));
        }
        String reversed = sb.toString();

        String rleStr = encodeRLE(reversed);
        System.out.println(rleStr);
        bw.write(rleStr);
        bw.newLine();
        bw.flush();
        socket.close();
    }
}
