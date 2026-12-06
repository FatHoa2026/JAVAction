# Magic Type: Bách Khoa

Game gõ phím học Java, lấy cảm hứng từ *Magic Touch*. Chạy bằng **Run (F6)** trong NetBeans
(lớp chính: `com.magictype.Main`). Nhớ **tắt bộ gõ tiếng Việt** (Unikey/EVKey) khi chơi.

## Cấu trúc package

```
com.magictype
├── Main                     Điểm vào: tạo cửa sổ
├── ui
│   └── GamePanel            Khung Swing: vòng lặp 16ms, nhận phím, gọi Game + Renderer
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
│   ├── SpellBook            Danh sách 6 chiêu
│   ├── Palette              Màu bóng bay
│   └── HighScoreStore       Lưu kỷ lục
├── game                     Luật chơi (KHÔNG biết gì về việc vẽ)
│   ├── Game                 Trạng thái + vòng lặp cập nhật
│   ├── Difficulty           Công thức độ khó theo học kỳ
│   ├── Spawner              Sinh kẻ địch + lọ phép
│   ├── TypingSystem         Gõ phím (nhiều từ cùng lúc), nổ bóng, tính điểm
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
