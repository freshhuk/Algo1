package org.test;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array = {86, 36, 14, 50, 64, 21, 2, 83, 82};
        System.out.println("Початковий масив: " + Arrays.toString(array));
        // Початок сортування вставками
        for (int i = 1; i < array.length; i++) {
            int current = array[i]; // Беремо наступний елемент для вставки
            // Знаходимо правильне місце для вставки
            int j = i;
            while (j > 0 && array[j - 1] > current) {
                System.out.printf("Знайшли елемент більший за %d: %d. Зсуваємо вправо.\n",
                        current, array[j - 1]);
                array[j] = array[j - 1];
                j--;
            }
            // Вставляємо елемент на своє місце
            array[j] = current;
            System.out.println("Вставили " + current + " на позицію " + j + ". Масив: " +
                    Arrays.toString(array));
        }
    }
}