package LT_TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CharacterStream1 {
    public static void main(String[] args) throws Exception{
        Socket socket = null;
        socket = new Socket("203.162.10.109", 2208);
        socket.setSoTimeout(5000);

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String code = "B21DCCN478;CuvYd5lJ";
        bw.write(code);
        bw.newLine();
        bw.flush();

        String received = br.readLine();
//        String received = "hello world this is a test example";
        System.out.println(received);
        String[] words = received.split(" ");
        List<String> list = new ArrayList<>();
        for(String word : words){
            list.add(word);
        }
        list.sort(Comparator.comparingInt(String::length).thenComparing(list::indexOf));

        String result = String.join(", ", list);
        System.out.println(result);
        bw.write(result);
        bw.newLine();
        bw.flush();

        socket.close();

    }
}
