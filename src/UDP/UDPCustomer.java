package UDP;


import java.io.*;
import java.net.*;

public class UDPCustomer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        // a. Gửi mã sinh viên và mã câu hỏi
        String message = ";B21DCCN478;kNCq81f0";
        byte[] requestData = message.getBytes();
        DatagramPacket requestPacket = new DatagramPacket(requestData, requestData.length, address, port);
        socket.send(requestPacket);

        // b. Nhận 8 byte requestId + đối tượng Customer
        byte[] buffer = new byte[1024];
        DatagramPacket responsePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(responsePacket);

        byte[] data = responsePacket.getData();
        String requestId = new String(data, 0, 8, "UTF-8");

        ByteArrayInputStream bais = new ByteArrayInputStream(data, 8, responsePacket.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Customer customer = (Customer) ois.readObject();

        // c. Xử lý thông tin
        String originalName = customer.getName();
        String fixedName = fixName(originalName);
        String formattedDate = formatDate(customer.getDayOfBirth());
        String userName = generateUserName(originalName);

        customer.setName(fixedName);
        customer.setDayOfBirth(formattedDate);
        customer.setUserName(userName);

        // Gửi lại 8 byte requestId + đối tượng Customer đã sửa đổi
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(customer);
        byte[] customerBytes = baos.toByteArray();

        byte[] finalData = new byte[8 + customerBytes.length];
        System.arraycopy(requestId.getBytes("UTF-8"), 0, finalData, 0, 8);
        System.arraycopy(customerBytes, 0, finalData, 8, customerBytes.length);

        DatagramPacket resultPacket = new DatagramPacket(finalData, finalData.length, address, port);
        socket.send(resultPacket);

        System.out.println("Sent corrected Customer:");
        System.out.println("Name: " + customer.getName());
        System.out.println("DOB: " + customer.getDayOfBirth());
        System.out.println("Username: " + customer.getUserName());

        ois.close();
        oos.close();
        socket.close();
    }

    // Đổi tên sang định dạng "DUONG, Nguyen Van Hai"
    static String fixName(String name) {
        String[] parts = name.trim().toLowerCase().split("\\s+");
        if (parts.length == 0) return "";

        String lastName = parts[parts.length - 1].toUpperCase();
        StringBuilder firstNames = new StringBuilder();
        for (int i = 0; i < parts.length - 1; i++) {
            firstNames.append(Character.toUpperCase(parts[i].charAt(0)))
                    .append(parts[i].substring(1)).append(" ");
        }
        return lastName + ", " + firstNames.toString().trim();
    }

    //  Đổi định dạng ngày từ mm-dd-yyyy sang dd/mm/yyyy
    static String formatDate(String mmddyyyy) {
        String[] parts = mmddyyyy.split("-");
        if (parts.length == 3) {
            return parts[1] + "/" + parts[0] + "/" + parts[2];
        }
        return mmddyyyy;
    }

    // Tạo userName: tên + ký tự đầu của họ và tên đệm
    static String generateUserName(String name) {
        String[] parts = name.trim().toLowerCase().split("\\s+");
        if (parts.length == 0) return "";

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length - 1; i++) {
            sb.append(parts[i].charAt(0));
        }
        sb.append(parts[parts.length - 1]); // tên cuối
        return sb.toString();
    }
}

