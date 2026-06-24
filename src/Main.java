public class Main {
    public static void main(String[] args) {

        int initialAmount = 150;
        int replenishment = 1100;
        int bonus;
        int finalAmount;

        if (replenishment > 1000) {
            bonus = replenishment / 100;
            System.out.println("Начислено бонусов " + bonus + " руб.");
        } else {
            bonus = 0;
            System.out.println("Бонусы не начислены");
        }
        finalAmount = initialAmount + replenishment + bonus;
        System.out.println("Итоговый быланс:" + finalAmount + "руб.");


    }
}