package TCP;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class TCPAddress {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2209);
        socket.setSoTimeout(5000);

        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

        // a. Gửi mã sinh viên và mã câu hỏi
        String code = "B21DCCN478;pM9oEMZY";
        oos.writeObject(code);
        oos.flush();

        // b. Nhận đối tượng Address
        Address addr = (Address) ois.readObject();
        System.out.println("Received Address: " + addr);

        // c. Chuẩn hóa thông tin
        addr.setAddressLine(normalizeAddressLine(addr.getAddressLine()));
        addr.setPostalCode(normalizePostalCode(addr.getPostalCode()));

        System.out.println("Modified Address: " + addr);

        // Gửi lại lên server
        oos.writeObject(addr);
        oos.flush();
        socket.close();
    }

    // Viết hoa chữ cái đầu, xóa ký tự đặc biệt, khoảng trắng thừa
    private static String normalizeAddressLine(String input) {
        input = input.replaceAll("[^a-zA-Z0-9\\s]", ""); // bỏ ký tự đặc biệt
        input = input.trim().replaceAll("\\s+", " ");     // xóa khoảng trắng thừa

        String[] words = input.toLowerCase().split(" ");
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1)).append(" ");
            }
        }

        return sb.toString().trim();
    }

    // Giữ lại số và dấu "-"
    private static String normalizePostalCode(String code) {
        return code.replaceAll("[^0-9\\-]", "");
    }
}
