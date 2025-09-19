package ru.kovaleva.itk;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Обертка над StringBuilder
 * Хранит историю снимков в виде строк
 */
public class UndoStringBuilder {

    private StringBuilder sb;

    private final Deque<String> history;

    private final int maxHistory;

    /**
     * Создаёт UndoStringBuilder с пустым содержимым
     * @param maxHistory максимальное количество снимков в истории
     */
    public UndoStringBuilder(int maxHistory) {
        this.sb = new StringBuilder();
        this.history = new ArrayDeque<>(maxHistory);
        this.maxHistory = maxHistory > 0 ? maxHistory : 32;
    }

    /**
     * Создаёт UndoStringBuilder инициализированный строкой
     * @param initial начальная строка
     * @param maxHistory максимальное количество снимков
     */
    public UndoStringBuilder(String initial, int maxHistory) {
        this.sb = new StringBuilder(initial);
        this.history = new ArrayDeque<>(maxHistory);
        this.maxHistory = maxHistory > 0 ? maxHistory : 32;
    }

    /**
     * Сохраняет текущее состояние в историю перед модификацией
     */
    private void saveSnapshot() {
        if (history.size() == maxHistory) {
            history.removeFirst();
        }
        history.addLast(sb.toString());
    }

    /**
     * Добавляет строку в конец.
     */
    public UndoStringBuilder append(String str) {
        saveSnapshot();
        sb.append(str);
        return this;
    }

    /**
     * Вставка строки в середину
     * Вставляет строку по указанному индексу
     * @param offset индекс по которому вставляется строка
     * @param str строка для вставки
     * @return текущий объект UndoStringBuilder
     */
    public UndoStringBuilder insert(int offset, String str) {
        saveSnapshot();
        sb.insert(offset, str);
        return this;
    }

    /**
     * Заменяет часть строки между start и end на новую строку
     * @param start начальный индекс (включительно)
     * @param end конечный индекс (исключительно)
     * @param str строка для замены
     * @return текущий объект UndoStringBuilder
     */
    public UndoStringBuilder replace(int start, int end, String str) {
        saveSnapshot();
        sb.replace(start, end, str);
        return this;
    }

    /**
     * Удаляет подстроку.
     */
    public UndoStringBuilder delete(int start, int end) {
        saveSnapshot();
        sb.delete(start, end);
        return this;
    }

    /**
     * Отменяет последнее изменение
     * @return true если undo выполнен, false если истории нет
     */
    public boolean undo() {
        if (history.isEmpty()) {
            return false;
        }
        String prev = history.removeLast();
        sb = new StringBuilder(prev);
        return true;
    }

    /**
     * Возвращает текущее содержимое строки
     * @return строковое представление содержимого
     */
    @Override
    public String toString() {
        return sb.toString();
    }
}
