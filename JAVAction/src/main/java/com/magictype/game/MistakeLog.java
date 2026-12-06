package com.magictype.game;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.magictype.model.Word;

/**
 * Ghi lại các từ khóa mà người chơi gõ sai trong một ván, để hiện lại ở màn hình game over.
 * "Gõ sai" = đang gõ dở một từ nhưng bấm một phím không làm từ nào trên màn hình tiến thêm.
 */
public class MistakeLog {

    /** Một từ khóa bị gõ sai và số lần sai. */
    public static class Entry {
        public final Word word;
        public int count;

        Entry(Word word) { this.word = word; }
    }

    // LinkedHashMap giữ thứ tự từ nào sai trước thì đứng trước
    private final Map<Word, Entry> entries = new LinkedHashMap<>();

    public void clear() { entries.clear(); }

    public void record(Word word) {
        entries.computeIfAbsent(word, Entry::new).count++;
    }

    public boolean isEmpty() { return entries.isEmpty(); }

    /** Số từ khóa khác nhau đã bị gõ sai. */
    public int size() { return entries.size(); }

    /** Tối đa `max` từ sai nhiều nhất, xếp giảm dần theo số lần sai (bằng nhau thì giữ thứ tự sai trước). */
    public List<Entry> top(int max) {
        List<Entry> list = new ArrayList<>(entries.values());
        list.sort((a, b) -> Integer.compare(b.count, a.count));
        return list.size() > max ? new ArrayList<>(list.subList(0, max)) : list;
    }
}