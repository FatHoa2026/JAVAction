package com.magictype.model;

/**
 * Các loại chiêu bổ trợ.
 */
public enum SpellType { //enum là kiểu dlieu định nghĩa các hằng số, mỗi khai báo này chính là 1 obj của SpellType
    //Constructor của enum luôn là private
	/** Pop(): nổ sạch mọi bóng. */
    CLEAR_ALL,
    /** Clear(): hạ kẻ địch gần mặt nước nhất. */
    KILL_LOWEST,
    /** RollBack(): hồi 1 mạng. */
    HEAL,
    /** Double(): nhân đôi điểm. */
    DOUBLE_SCORE
}
