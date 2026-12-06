package com.magictype.data;

import java.awt.Color;

import com.magictype.model.Spell;
import com.magictype.model.SpellType;

/**
 * Danh sách các chiêu bổ trợ. Muốn thêm chiêu thì thêm vào đây rồi xử lý trong SpellCaster.
 */
public final class SpellBook {
    private SpellBook() { }

    public static final Spell[] ALL = {
            new Spell(SpellType.CLEAR_ALL, "Clear()", "Nổ sạch mọi bóng",
                    "Qua môn hết! Dọn sạch MỌI bóng bay trên màn hình", new Color(235, 70, 80)),
            new Spell(SpellType.KILL_LOWEST, "Pop()", "Hạ kẻ địch gần nước nhất",
                    "Phúc khảo thành công: hạ gục kẻ địch gần mặt nước nhất", new Color(80, 190, 120)),
            new Spell(SpellType.HEAL, "RollBack()", "Hồi 1 mạng",
                    "Điểm rèn luyện cao: hồi lại 1 mạng", new Color(235, 90, 90)),
            new Spell(SpellType.DOUBLE_SCORE, "Double()", "Nhân đôi điểm trong 10s",
                    "Có học bổng: điểm nhân đôi trong 10 giây", new Color(240, 190, 50))
    };

    /** Lấy chiêu theo loại. */
    public static Spell of(SpellType type) {
        for (Spell s : ALL) if (s.type == type) return s;
        throw new IllegalArgumentException(String.valueOf(type)); //nếu có type chưa đc định nghĩa thì thay vì hàm return null(gây lỗi khó tìm) thì throw sẽ báo lỗi luôn ở đây
        //IllegalArgumentException thừa kế từ RuntimeException nên ko cần có try-catch
    }
}
