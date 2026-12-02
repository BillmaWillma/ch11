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

    public boolean insert(int n) {
		boolean ans = false;
        if (!isSoldOut()) {
            insert += n;
            ans = true;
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

//	Reflection:
//	
//	Purchase returns -1 whenever there are not enough credits to purchase a chip and whenever there are no more chips left to sell.
//	purchase(200) returns false because there are no more chips left in the object (i.e. isSoldOut() is true). Hence it does nothing (does not add 200 to the object's field).
//	"sold" for getTotalSold() has to be static as it increases by 1 whenever any object uses purchase(). The last line gace this hint.
//	
