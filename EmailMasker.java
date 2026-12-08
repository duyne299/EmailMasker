import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmailMasker {

    /**
     * Lấy ra các phần tử có chứa ký tự '@', sau đó:
     * - bỏ hết các ký tự '@' đứng trước '@' cuối cùng,
     * - thay phần sau '@' cuối cùng bằng "...".
     */
    public static List<String> maskEmails(List<String> input) {
        List<String> result = new ArrayList<>();
        if (input == null) {
            return result;
        }
        for (String s : input) {
            if (s == null || !s.contains("@")) {
                continue;
            }
            int lastAt = s.lastIndexOf('@');
            String prefix = s.substring(0, lastAt).replace("@", "");
            result.add(prefix + "@...");
        }
        return result;
    }

    public static void main(String[] args) {
        List<String> data = Arrays.asList(
                "Java", "JavaCore", "List", "ArrayList",
                "tran.the.dung@vsi-international.com",
                "dungtt@gmail.com", "d@ung@vsi-international.com",
                "VietSoftw@re@vsi-international.com",
                "d@ung@vsi-international.com",
                "@@@gmail.com");

        List<String> masked = maskEmails(data);
        for (String s : masked) {
            System.out.println(s);
        }
    }
}
