package com.magictype.data;

import java.util.ArrayList;
import java.util.List;

import com.magictype.model.Word;

/**
 * Ngân hàng từ khóa Java hiện trên bóng. Muốn thêm từ mới thì thêm một dòng w(độ_khó, "từ", "giải thích").
 */
public final class WordBank {
    private WordBank() { }

    public static final List<Word> ALL = new ArrayList<>(); //<> để trống vì java tự suy ra từ vế trái. AL implements List nên khai báo như này auto upcast

    private static void w(int tier, String text, String meaning) { ALL.add(new Word(tier, text, meaning)); }

    static { /*thay vì dùng public static void main để chạy cái đống này (ta chỉ chạy mỗi class Main thì cái
    này sẽ bị bỏ qua khiến cho ALL của class này rỗng) thì ta dùng khối static này. Nó sẽ đc Java tự chạy khi 1
    class nào khác dùng class WordBank này, khi đó ALL sẽ đc nạp */
    	
        // Tier 1: từ ngắn, cơ bản
        w(1, "int", "Kiểu số nguyên 32-bit");
        w(1, "long", "Kiểu số nguyên 64-bit");
        w(1, "char", "Kiểu ký tự (một ký tự Unicode 16-bit)");
        w(1, "byte", "Kiểu số nguyên 8-bit (-128 đến 127)");
        w(1, "if", "Rẽ nhánh: chỉ chạy khi điều kiện đúng");
        w(1, "else", "Nhánh chạy khi điều kiện của if sai");
        w(1, "for", "Vòng lặp thường dùng khi biết trước số lần lặp");
        w(1, "new", "Tạo một đối tượng (instance) mới");
        w(1, "try", "Bọc đoạn code có thể phát sinh ngoại lệ");
        w(1, "void", "Phương thức không trả về giá trị");
        w(1, "null", "Tham chiếu không trỏ tới đối tượng nào");
        w(1, "true", "Giá trị đúng của kiểu boolean");
        w(1, "this", "Tham chiếu tới chính đối tượng hiện tại");
        w(1, "case", "Một nhánh trong câu lệnh switch");
        w(1, "do", "Vòng lặp do-while: luôn chạy ít nhất một lần");
        w(1, "main", "Phương thức bắt đầu chạy chương trình");
        w(1, "enum", "Kiểu liệt kê một tập hằng số cố định");

        // Tier 2: từ khóa trung bình
        w(2, "class", "Khai báo lớp - bản thiết kế của đối tượng");
        w(2, "static", "Thuộc về lớp, dùng được mà không cần tạo đối tượng");
        w(2, "public", "Phạm vi truy cập: mọi nơi đều dùng được");
        w(2, "private", "Phạm vi truy cập: chỉ dùng bên trong lớp");
        w(2, "final", "Không thể gán lại / ghi đè / kế thừa");
        w(2, "String", "Lớp biểu diễn chuỗi ký tự (bất biến)");
        w(2, "double", "Kiểu số thực 64-bit");
        w(2, "float", "Kiểu số thực 32-bit");
        w(2, "boolean", "Kiểu logic: chỉ có true hoặc false");
        w(2, "while", "Lặp khi điều kiện còn đúng");
        w(2, "break", "Thoát ngay khỏi vòng lặp hoặc switch");
        w(2, "return", "Trả về giá trị và kết thúc phương thức");
        w(2, "catch", "Bắt và xử lý ngoại lệ ném ra từ khối try");
        w(2, "switch", "Rẽ nhiều nhánh theo giá trị của biểu thức");
        w(2, "import", "Nạp lớp / gói khác vào để sử dụng");
        w(2, "package", "Khai báo gói (thư mục logic) chứa lớp");
        w(2, "extends", "Kế thừa từ một lớp cha");
        w(2, "super", "Tham chiếu tới lớp cha");
        w(2, "throw", "Ném ra một ngoại lệ");

        // Tier 3: khái niệm nâng cao, từ dài
        w(3, "interface", "Giao diện: tập các phương thức mà lớp phải cài đặt");
        w(3, "implements", "Lớp cài đặt (hiện thực) một interface");
        w(3, "abstract", "Lớp / phương thức trừu tượng, chưa hoàn chỉnh");
        w(3, "protected", "Truy cập được trong cùng gói và từ lớp con");
        w(3, "ArrayList", "Danh sách động, tự tăng kích thước");
        w(3, "HashMap", "Lưu cặp key-value, tra cứu nhanh theo key");
        w(3, "Exception", "Lớp cha của hầu hết các ngoại lệ");
        w(3, "Scanner", "Lớp đọc dữ liệu nhập từ bàn phím hoặc tệp");
        w(3, "@Override", "Đánh dấu phương thức ghi đè phương thức lớp cha");
        w(3, "instanceof", "Kiểm tra một đối tượng có thuộc kiểu nào đó không");
        w(3, "continue", "Bỏ qua phần còn lại, sang lượt lặp kế tiếp");
        w(3, "finally", "Khối luôn được chạy sau try / catch");
        w(3, "throws", "Khai báo phương thức có thể ném ra ngoại lệ");
        w(3, "toString", "Trả về chuỗi mô tả đối tượng");
        w(3, "equals", "So sánh NỘI DUNG hai đối tượng (khác với ==)");
        w(3, "Integer", "Lớp bao (wrapper) của kiểu int");
        w(3, "System.out.println", "In ra màn hình rồi xuống dòng");
        w(3, "synchronized", "Chỉ cho một luồng truy cập tại một thời điểm");
    }
}
