//
//[Mã câu hỏi (qCode): YtROW8uR].  Một chương trình server cho phép kết nối qua TCP tại cổng 2207 (hỗ trợ thời gian liên lạc tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu xây dựng chương trình client thực hiện giao tiếp với server sử dụng luồng data (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự:
//        a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
//        Ví dụ: "B10DCCN002;B4C5D6E7"
//        b. Nhận chuỗi chứa mảng số nguyên từ server, các phần tử được phân tách bởi dấu phẩy ",". Ví dụ: "1,3,2,5,4,7,6"
//        c. Tính số lần đổi chiều và tổng độ biến thiên trong dãy số.
//        - Đổi chiều: Khi dãy chuyển từ tăng sang giảm hoặc từ giảm sang tăng
//        -   Độ biến thiên: Tổng giá trị tuyệt đối của các hiệu số liên tiếp
//        Gửi lần lượt lên server: số nguyên đại diện cho số lần đổi chiều, sau đó là số nguyên đại diện cho tổng độ biến thiên. Ví dụ: Với mảng "1,3,2,5,4,7,6", số lần đổi chiều: 5 lần, Tổng độ biến thiên 11 -> Gửi lần lượt số nguyên 5 và 11 lên server.
//        d. Đóng kết nối và kết thúc chương trình.
package LT_TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

import static java.lang.Math.abs;

public class DataStream_solandoichieu {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        socket.setSoTimeout(5000);

        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        String code = "B21DCCN478;YtROW8uR";
        dos.writeUTF(code);
        dos.flush();

        String received = dis.readUTF();
        String[] numbers = received.split(",");
        int[] num = new int[numbers.length];
        for(int i = 0; i < numbers.length; i++){
            num[i] = Integer.parseInt(numbers[i]);
        }

        //tinh so lan doi chieu va do bien thien
        int changeCount = 0;
        int total = 0;
        int preDiff = 0;

        for(int i = 1; i < num.length; i++){
            int diff = num[i] - num[i-1];
            total += abs(diff);

            if(diff != 0){
                if(preDiff != 0 && (diff > 0)!=(preDiff >0)){
                    changeCount++;
                }
                preDiff = diff;
            }
        }
        dos.writeInt(changeCount);
        dos.writeInt(total);
        dos.flush();

        socket.close();

    }
}
