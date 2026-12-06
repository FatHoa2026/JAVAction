# JAVAction: Bách Khoa

Game gõ phím học Java, lấy cảm hứng từ *Magic Touch*. Sinh viên đứng giữa mùa ngập, gõ đúng từ khóa Java
trên bóng bay để hạ kẻ địch (Học lại / Nợ môn / Thầy) trước khi chúng chạm mặt nước.

## Chạy game

- **NetBeans**: nhấn **Run (F6)** (lớp chính: `com.magictype.Main`).
- **Dòng lệnh** (cần JDK 11 trở lên, dự án dùng Maven):

  ```
  mvn compile
  java -cp target/classes com.magictype.Main
  ```

Nhớ **tắt bộ gõ tiếng Việt** (Unikey/EVKey) khi chơi. Java phân biệt chữ HOA / thường.

## Cách chơi và phím điều khiển

| Phím | Tác dụng |
|---|---|
| Các phím chữ | Gõ từ khóa trên bóng bay để làm nổ. Gõ nhiều từ cùng lúc được |
| Gõ tên chiêu (`Clear()`, `Pop()`...) | Dùng chiêu bổ trợ khi bong bóng chiêu bay ngang trời |
| `Backspace` | Xóa tiến độ các từ đang gõ dở |
| `Esc` | Tạm dừng / chơi tiếp |
| `Enter` | Bắt đầu (ở menu) hoặc học lại (ở màn hình game over) |
| `Tab` | Ở màn hình game over: mở / đóng trang **ôn lại từ khóa gõ sai** |

### Ôn lại từ khóa gõ sai

Trong lúc chơi, game ghi lại những từ khóa bạn gõ sai. Sau khi thua, nếu có từ bị gõ sai thì màn hình
game over hiện dòng gợi ý; nhấn **Tab** để xem tối đa 5 từ sai nhiều nhất, kèm nghĩa tiếng Việt và số lần sai
(từ còn lại được gộp vào dòng "… và N từ khóa khác"). Nhấn **Tab** lần nữa để quay lại, hoặc **Enter** để chơi lại.

Một lần **gõ sai** được tính khi bạn đang gõ dở một từ nhưng bấm một phím không làm bất kỳ từ nào trên màn hình
tiến thêm. Lúc đó mọi từ đang gõ dở đều bị ghi một lần sai, combo về 0 và màn hình nháy đỏ.
Danh sách sai được xóa mỗi khi bắt đầu ván mới.

## Cấu trúc package

```
com.magictype
├── Main                     Điểm vào: tạo cửa sổ
├── ui
│   └── GamePanel            Khung Swing: vòng lặp 16ms, nhận phím (Enter, Esc, Backspace, Tab), gọi Game + Renderer
├── config
│   ├── GameConfig           Hằng số: kích thước, số mạng, thời gian chiêu...
│   └── Fonts                Các font
├── model                    Dữ liệu thuần, không có logic vẽ
│   ├── Word, Spell, SpellType
│   ├── Typable ─┬─ Balloon  Thứ gõ được: bóng bay / bong bóng chiêu
│   │            └─ Potion
│   ├── Enemy, EnemyType     Kẻ địch (Học lại / Nợ môn / Thầy)
│   ├── Particle, FloatText, Bolt, Debris
│   └── GameState            MENU / PLAYING / PAUSED / GAME_OVER
├── data
│   ├── WordBank             Từ khóa Java hiện trên bóng
│   ├── SpellBook            Danh sách 4 chiêu
│   ├── Palette              Màu bóng bay
│   └── HighScoreStore       Lưu kỷ lục
├── game                     Luật chơi
│   ├── Game                 Trạng thái + vòng lặp cập nhật (có cờ showReview cho trang ôn lại)
│   ├── Difficulty           Công thức độ khó theo học kỳ
│   ├── Spawner              Sinh kẻ địch + lọ phép
│   ├── TypingSystem         Gõ phím (nhiều từ cùng lúc), nổ bóng, tính điểm, ghi nhận lần gõ sai
│   ├── MistakeLog           Sổ ghi các từ khóa gõ sai trong một ván (từ + số lần sai)
│   ├── SpellCaster          Hiệu ứng từng chiêu
│   ├── ParticleEffects      Tạo hạt: nổ, nước bắn, tia lửa
│   └── Scenery              Mây, mưa, rác trôi
└── render                   Chỉ vẽ, đọc trạng thái từ Game
    ├── Renderer             Điều phối thứ tự vẽ một khung hình
    ├── BackgroundPainter    Trời, nước ngập, rác, mưa
    ├── LibraryPainter       Thư viện Tạ Quang Bửu (vẽ sẵn 1 lần)
    ├── EnemyPainter         Kẻ địch + dây + bóng
    ├── PotionPainter / SpellIcons   Bong bóng chiêu + biểu tượng
    ├── StudentPainter       Sinh viên cầm máy tính
    ├── EffectsPainter       Tia phép, sóng chiêu, hạt, chữ nổi
    ├── HudPainter           Điểm, mạng, combo, thanh "vừa học"
    ├── ScreenPainter        Menu, tạm dừng, game over
    ├── MistakePainter       Dòng gợi ý + trang ôn lại từ khóa gõ sai (sau game over)
    └── sprite
        ├── HocLaiSprite, NoMonSprite, ThaySprite   Hình 3 loại kẻ địch
        └── SpriteParts      Tay, chân dùng chung
```

## Muốn sửa gì thì vào đâu?

| Muốn... | Sửa ở |
|---|---|
| Thêm / sửa từ khóa Java | `data/WordBank.java` (thêm dòng `w(độ_khó, "từ", "giải thích")`) |
| Đổi số mạng, thời gian chiêu, kích thước cửa sổ | `config/GameConfig.java` |
| Game dễ / khó hơn (tốc độ rơi, số kẻ địch...) | `game/Difficulty.java` |
| Đổi tên / mô tả / màu chiêu | `data/SpellBook.java` |
| Thêm chiêu mới | `model/SpellType.java` + `data/SpellBook.java` + `game/SpellCaster.java` + biểu tượng ở `render/SpellIcons.java` |
| Đổi cách tính điểm, combo, luật gõ | `game/TypingSystem.java` |
| Đổi điều kiện tính là "gõ sai" | `game/TypingSystem.java` (hàm `typeChar`) |
| Đổi cách ghi / sắp xếp từ gõ sai | `game/MistakeLog.java` |
| Đổi giao diện trang ôn lại (số dòng, màu, chữ) | `render/MistakePainter.java` (hằng `MAX_ROWS`) |
| Đổi phím điều khiển | `ui/GamePanel.java` (`keyPressed`) và `game/Game.java` (`pressEnter`, `pressTab`...) |
| Đổi xác suất xuất hiện Học lại / Nợ môn / Thầy | `game/Spawner.java` (hàm `spawnEnemy`) |
| Vẽ lại sinh viên | `render/StudentPainter.java` |
| Vẽ lại thầy / học lại / nợ môn | `render/sprite/ThaySprite.java`, `NoMonSprite.java`, `HocLaiSprite.java` |
| Đổi nền thư viện | `render/LibraryPainter.java` |
| Đổi nền nước, mưa, rác | `render/BackgroundPainter.java` |
| Đổi chữ trên menu / game over | `render/ScreenPainter.java` |
| Đổi thanh điểm, mạng | `render/HudPainter.java` |

## Quy ước

- Package `game` không import gì từ `render` hay `ui`, nên có thể test logic mà không cần cửa sổ.
- Mỗi lớp vẽ chỉ làm một việc và nhận `Game` qua constructor để đọc trạng thái.
- Dữ liệu "gõ sai" nằm ở `game.mistakes` (logic), còn `MistakePainter` chỉ đọc ra để vẽ.
