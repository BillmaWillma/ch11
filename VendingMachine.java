public class VendingMachine {
    private int chips, price, insert;
    private String name;
    private boolean sell;
    private static int sold;

    public VendingMachine(String s, int n, int t) {
        name = s;
        chips = n;
        price = t;
        insert = 0;
    }

    public static int getTotalSold() {
        return sold;
    }

    public int cancel() {
        int ans = insert;
        insert = 0;
        return ans;
    }

    public String toString() {
        return name + ": " + chips + " left @ " + price + "c, credit " + insert + "c";
    }

    public int insert(int n) {
        int ans = -1;
        if (!isSoldOut()) {
            insert += n;
            ans = insert;
        }
        return ans;
    }

    public boolean isSoldOut() {
        return chips == 0;
    }

    public int purchase() {
        int ans = -1;
        if (insert - price >= 0 && chips > 0) {
            sold++;
            insert -= price;
            ans = insert;
            chips--;
            sell = true;
            insert = 0;
        } else
            sell = false;
        return ans;
    }

    public int getCredit() {
        return insert;
    }
}
