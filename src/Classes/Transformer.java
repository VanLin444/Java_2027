package Classes;

// Абстрактный класс -
public abstract class Transformer {
    private String name;
    private String fraction;
    private int power;

    // Конструктор - вызывается при создании объекта | НЕ наследуется | НЕЛЬЗЯ переопределять | МОЖНО перегружать
    public Transformer(String name, String fraction, int power) {
        this.name = name;
        this.fraction = fraction; // this - это ссылка на текущий объект
        this.power = power;
    }

    // Геттер - это метод, предназначенный для получения значения поля объекта или вычисляемого свойства.
    public String getInfo() {
        return this.name + " " + this.fraction + " " + this.power;
    }

    // Сеттер - это метод, предназначенный для установки или изменения значения поля объекта.
    public void setFraction(String fraction) {
        this.fraction = fraction;
    }

    // Обязательный контракт для наследников (без тела)
    public abstract void battleCry();
}
