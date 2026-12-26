public class StringInf {
    public static void main(String[] args) {
        String original = "The bird of Hermes is my name, eating my wings to make me tame";
        String copyAddres = original; // В перменной находится только копия ссылки на значение в памяти
        // В Стринг пуле уже есть такя строка поэтому в переменной будет ссылка на этот же объект
        String pool = "The bird of Hermes is my name, eating my wings to make me tame";
        String copyValue = new String(original); // В перменной находится копия значения переменной original

        // == сравнивает значений в перменной,а equals значение в памяти
        System.out.println(original == copyAddres); // true адреса совпадают
        System.out.println(original == copyValue); // false адреса разные , но значения одинаковые
        System.out.println(original.equals(copyValue)); // true значения переменных совпадают
        System.out.println(original == pool); // Ссылки у них будут одинаковыми
        System.out.println(original.equals(pool)); // Ссылки у них будут одинаковыми
        /*
            Метод intern() возвращает ссылку на канонический( кто первым попал в String Pool) объект строки из пула.
            Если строки с таким содержимым в пуле ещё нет, она добавляется туда.
        */
        System.out.println(original == copyValue.intern());

        System.out.println("Текст в верхнем регистре : " + original.toUpperCase());
        System.out.println("Длина строки : " + original.length());
    }
}
