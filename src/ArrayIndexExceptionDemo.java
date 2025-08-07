public class ArrayIndexExceptionDemo {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        try {
            System.out.println("Попытка получить элемент с индексом 5:");
            int value = numbers[5];
            System.out.println("Значение: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано исключение: " + e.toString());
            System.out.println("Сообщение: " + e.getMessage());
            System.out.println("Индекс за пределами массива!");
        }

        System.out.println("\nПродолжение выполнения программы после обработки исключения");
    }
}