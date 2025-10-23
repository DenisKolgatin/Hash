import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        String source = "CACABABABCCCAABAC";
        System.out.println(hasRepeats(source, 4)); // true, т.к. ABAB встречается два раза
        System.out.println(hasRepeats(source, 5)); // false
    }

    public static boolean hasRepeats(String source, int size) {
        Set<LazyString> slices = new HashSet<>(); // Множество всех подстрок длины size
        LazyString prev = null; // Переменная для сохранения предыдущей подстроки
        for (int i = 0; i <= source.length() - size; i++) { // Перебор всех мест старта подстроки
            LazyString slice;
            if (prev == null) {
                // Первую подстроку создаём конструктором за O(size)
                slice = new LazyString(source, i, i + size);
            } else {
                // Все остальные через сдвиг вправо от предыдущей подстроки за O(1)
                slice = prev.shiftRight();
            }
            if (slices.contains(slice)) { // Проверка на наличие повтора этой подстроки
                return true; // Если уже встречали, значит есть повтор
            } else {
                slices.add(slice); // Иначе запоминаем подстроку
            }
            prev = slice; // Обновляем переменную для следующей итерации
        }
        return false; // Повторов нет
    }
}

class LazyString {
    private String source; // Ссылка на исходную строку
    private int start, end; // Границы подстроки
    private int hash; // Предвычисленный хеш

    private LazyString() {}

    public LazyString(String source, int start, int end) {
        this.source = source;
        this.start = start;
        this.end = end;

        // Вычисляем хеш как сумму кодов символов подстроки
        this.hash = 0;
        for (int i = start; i < end; i++) {
            this.hash += source.charAt(i);
        }
    }

    public LazyString shiftRight() {
        // Создаём новую подстроку, сдвинутую на один символ вправо
        LazyString shifted = new LazyString();
        shifted.source = source;
        shifted.start = start + 1;
        shifted.end = end + 1;

        // Пересчитываем хеш за O(1):
        // Вычитаем код символа, который вышел, и прибавляем код нового символа
        if (shifted.end <= source.length()) {
            shifted.hash = hash - source.charAt(start) + source.charAt(end);
        } else {
            shifted.hash = hash; // На случай выхода за границы (не должно происходить в нашей задаче)
        }

        return shifted;
    }

    public int length()