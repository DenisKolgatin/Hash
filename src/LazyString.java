class LazyString {
    private String source; // Ссылка на исходную строку
    private int start, end; // Границы подстроки
    private int hash; // Предвычисленный хеш

    private LazyString() {}

    public LazyString(String source, int start, int end) {
        this.source = source;
        this.start = start;
        this.end = end;

        // Вычисляем хеш по классическому алгоритму для строки
        this.hash = 0;
        int P = 53;
        int mult = 1;
        for (int i = start; i < end; i++) {
            this.hash += mult * source.charAt(i);
            mult *= P;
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

    public int length() {
        return end - start;
    }

    public boolean equals(LazyString that) {
        // Если длины не равны, подстроки не равны
        if (length() != that.length()) {
            return false;
        }

        // Проверяем символы посимвольно
        for (int i = 0; i < length(); i++) {
            char myChar = source.charAt(start + i);
            char thatChar = source.charAt(that.start + i);
            if (myChar != thatChar) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return hash; // Возвращаем предвычисленный хеш
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LazyString that = (LazyString) o;
        return this.equals(that);
    }
}