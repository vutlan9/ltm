package TCP;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class TCPProduct {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2209);
        socket.setSoTimeout(5000);

        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());

        // a. Gửi mã sinh viên và mã câu hỏi
        String code = "B21DCCN478;VTcoZq5q";
        oos.writeObject(code);
        oos.flush();

        // b. Nhận đối tượng Product
        Product product = (Product) ois.readObject();
        System.out.println("Received Product: " + product);

        // c. Tính discount = tổng các chữ số phần nguyên của price
        int discount = calculateDigitSum((int) product.getPrice());
        product.setDiscount(discount);
        System.out.println("Modified Product: " + product);

        // d. Gửi lại đối tượng đã sửa
        oos.writeObject(product);
        oos.flush();

        socket.close();
    }

    private static int calculateDigitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}
