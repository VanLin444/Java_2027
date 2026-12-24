public class Types {
    public static void main(String[] args) {
        String name = "Олег"; // Строковая переменная
        // Примитивы
        char rank = 'S'; // Символьный тип
        int level = 4; // Целочисленная переменная
        long score = 88L;
        float manaRes = 5.1f;
        double killCoef = 4.7D; // Число с плавающей точкой
        boolean player = true; // Логический тип true или false
        byte system = 64; // Тип Байт от -128 до 127 // Переполнение : byte system = (byte) (1 + 127); // = -128
        short driverVer = 244; // Тип Шорт от -32768 до 32767
        //
        System.out.println("Игрок : " + name + "\n" + "Level : " + level + "\n" + "Score : " + score + "\n" + "K/D : " + killCoef);
        System.out.println("--------------------------------");

        // Eсли хотя бы с одной стороны от + текст, плюс склеивает
        System.out.println(7 + 2); // 9
        System.out.println("7" + 2); // 72
        System.out.println(2 + "7"); // 27
        System.out.println("--------------------------------");

        // Арифметические операторы
        int price = 110;
        int discount = 20;
        System.out.println(price + 25); // 135
        System.out.println(price - 25); // 85
        System.out.println(price * 4); // 440
        System.out.println(price / 25); // 4 int / int = int
        System.out.println(price % 25); // 10
        System.out.println("--------------------------------");
    }
}
