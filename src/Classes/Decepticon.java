package Classes;

public class Decepticon extends Transformer{
    private boolean airMode;
    private String rank;

    public Decepticon(String name, String fraction, int power, boolean airMode, String rank) {
        super(name, fraction, power); // Вызов конструктора родительского класса
        this.airMode = airMode;
        this.rank = rank;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " " + this.airMode + " " + this.rank;
    }

    public void battleCry() {
        System.out.println("Десептиконы, в атаку!");
    }
}
