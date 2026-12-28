package Classes;

public class Main {
    public static void main(String[] args) {
        Decepticon decepticon = new Decepticon("Megatron", "decepticons", 11000, true, "Leader");
        System.out.println(decepticon.getInfo());
        decepticon.battleCry();
    }
}
