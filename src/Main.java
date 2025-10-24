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