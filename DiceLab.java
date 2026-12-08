public class DiceLab {
    public static void main(String[] args) {
        Die one = new Die();
        Die two = new Die();
        int i = 0;
        int addToSeven = 0;
        while (i < 100) {
            if (one.roll() + two.roll() == 7) {
                addToSeven++;
            }
            i++;
        }
        double percent = 100.0 * addToSeven / 100.0;
        System.out.println("Two dices add up to 7 for " + addToSeven + " times, "
            + "for a possibilty of " + percent + " percent.");
        Die Y1 = new Die(5);
        Die Y2 = new Die(5);
        Die Y3 = new Die(5);
        Die Y4 = new Die(5);
        Die Y5 = new Die(5);
        int k = 0;
        int val = 0;
        while (Y1.roll() != Y2.roll() || Y3.roll() != Y2.roll() || Y3.roll() != Y4.roll()
            || Y4.roll() != Y5.roll()) {
            k++;
            val = Y1.roll();
        }
        System.out.println("It took a total of " + k + " rolls to get the same value of " + val
            + " for all 5 dices.");
        int h = 0;
        int p20 = 0;
        int p6 = 0;
        Die d20 = new Die(20);
        Die d1 = new Die();
        Die d2 = new Die();
        while (h < 10000) {
            while (d20.roll() != 15) {
                p20++;
            }
            while (d1.roll() + d2.roll() != 9) {
                p6++;
            }
            h++;
        }
        if (p20 < p6) {
            System.out.println( "A d20 roll of 15 is more likely.");
        } else if (p6 < p20) {
            System.out.println("A 2d6 roll is more likely.");
        } else {
            System.out.println("Either is more likely.");
        }
    }
}
