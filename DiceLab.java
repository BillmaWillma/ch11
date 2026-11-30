public class DiceLab {
    public static void main(String[] args) {
        // B1a:

        int B1a = 0;
        Die a = new Die();
        Die b = new Die();
        for (int i = 1; i <= 1000; i++) {
            if (a.roll() + b.roll() == 7) {
                B1a++;
            }
        }
        System.out.println("Number of times where a+b=7: " + B1a
            + "   Percentage: " + (double) B1a / 1000.0 * 100 + "%");

        //--------------------------------------------------------------------------------------------------------------------------------------------------
        // B1b:

        int B1b = 0;
        Die c = new Die();
        Die d = new Die();
        Die e = new Die();
        while (a.roll() != b.roll() || a.roll() != c.roll() || a.roll() != d.roll()
            || a.roll() != e.roll()) {
            B1b++;
        }
        System.out.println("Yahtzee at " + B1b + " rolls     Value of side: " + d.getValue());

        //--------------------------------------------------------------------------------------------------------------------------------------------------
        // B1C:

        int B1c = 0;
        int B1cc = 0;
        Die f = new Die(20);
        for (int i = 1; i <= 10000; i++) {
            if (f.roll() >= 15) {
                B1c++;
            }
            if (a.roll() + b.roll() >= 9) {
                B1cc++;
            }
        }
        System.out.println("d20>=15 : " + B1c + "   2d6>=9: " + B1cc);
        // It is more likely for a D20 to roll a number 15 or more than for 2 D6s to roll numbers
        // that are valued 9 or more when combined.
    }
}
