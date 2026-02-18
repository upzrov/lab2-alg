package org.example;

// Клас Хеш-таблиці
class HashTable {

    private Rectangle[] arr;
    private boolean[] isDeleted; // Масив маркерів для лінивого видалення
    private int size;
    private final int PRIME = 7; // PRIME – число, менше за TABLE_SIZE

    public HashTable(int size) {
        this.arr = new Rectangle[size];
        this.isDeleted = new boolean[size];
        this.size = size;
    }

    // Перша хеш-функція (метод ділення)
    private int hashFunc(Rectangle rect) {
        int key = (int) rect.P;
        return key % size;
    }

    // Друга хеш-функція для подвійного хешування
    private int hashFunc2(Rectangle rect) {
        int key = (int) rect.P;
        return PRIME - (key % PRIME);
    }

    // Вставка з подвійним хешуванням
    public boolean insert(Rectangle rect) {
        int index = hashFunc(rect);

        // Враховуємо маркери видалених комірок
        if (arr[index] == null || isDeleted[index]) {
            arr[index] = rect;
            isDeleted[index] = false;
            return true;
        } else {
            if (!arr[index].equals(rect)) {
                return collision(index, rect);
            }
        }
        return false;
    }

    // Вирішення колізії (Подвійне хешування)
    private boolean collision(int index, Rectangle rect) {
        int newInd = index;
        int hash2 = hashFunc2(rect);

        for (int i = 1; i < size; i++) {
            newInd = (index + i * hash2) % size; // (hash1(key) + i * hash2(key)) % TABLE_SIZE

            if (arr[newInd] == null || isDeleted[newInd]) {
                arr[newInd] = rect;
                isDeleted[newInd] = false;
                return true;
            }
            if (arr[newInd].equals(rect) && !isDeleted[newInd]) return false;
        }
        System.out.println("Колізію не вирішено, таблиця заповнена.");
        return false;
    }

    // Видалення за критерієм: площа менша за задану
    public void deleteByAreaCriteria(double maxArea) {
        System.out.println("\nВидалення елементів з площею менше " + maxArea);
        for (int i = 0; i < size; i++) {
            if (arr[i] != null && !isDeleted[i]) {
                if (arr[i].S < maxArea) {
                    // Коли ми видаляємо ключ, ми не можемо просто помістити NULL
                    isDeleted[i] = true; // Логічне видалення
                    System.out.println(
                        "Видалено з індексу " + i + ": " + arr[i].toString()
                    );
                }
            }
        }
    }

    // Видалення конкретного ключа (периметра)
    public void deleteByKey(double key) {
        System.out.println("\nВидалення елемента з ключем P = " + key);
        int intKey = (int) key;
        int index = intKey % size;
        int hash2 = PRIME - (intKey % PRIME);

        for (int i = 0; i < size; i++) {
            int newInd = (index + i * hash2) % size;

            if (arr[newInd] == null) {
                break; // Якщо зустріли пусту комірку, елемента точно немає
            }

            // Порівнюємо ключі (з невеликою похибкою для double)
            if (!isDeleted[newInd] && Math.abs(arr[newInd].P - key) < 0.001) {
                isDeleted[newInd] = true; // маркуємо слот
                System.out.println(
                    "Елемент за індексом " + newInd + " успішно видалено."
                );
                return;
            }
        }
        System.out.println("Елемент з ключем " + key + " не знайдено.");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nВміст хеш-таблиці:\n");

        for (int i = 0; i < size; i++) {
            if (arr[i] != null && !isDeleted[i]) {
                sb.append(
                    String.format("Індекс %d: %s\n", i, arr[i].toString())
                );
            } else if (isDeleted[i]) {
                sb.append(String.format("Індекс %d: [ВИДАЛЕНО]\n", i));
            } else {
                sb.append(String.format("Індекс %d: [ПУСТО]\n", i));
            }
        }
        return sb.toString();
    }
}
