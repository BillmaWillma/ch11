public class MainC3 {
    public static void main(String[] args) {
        VendingMachine chips = new VendingMachine("Chips", 2, 150);
        VendingMachine juice = new VendingMachine("Juice", 5, 225);
        System.out.println(chips);
        System.out.println(VendingMachine.getTotalSold());
        chips.insert(100);
        System.out.println(chips.purchase());
        chips.insert(100);
        System.out.println(chips.getCredit());
        System.out.println(chips.purchase());
        System.out.println(chips);
        chips.insert(500);
        System.out.println(chips.purchase());
        System.out.println(chips.purchase());
        System.out.println(chips.isSoldOut());
        System.out.println(chips.insert(200));
        System.out.println(chips);
        juice.insert(200);
        System.out.println(juice.purchase());
        System.out.println(juice.cancel());
        System.out.println(juice);
        juice.insert(225);
        System.out.println(juice.purchase());
        System.out.println(VendingMachine.getTotalSold());
    }
}

//output: 8
//
//	Chips: 2 left @ 150c, credit 0c
//	0
//	-1
//	200
//	50
//	Chips: 1 left @ 150c, credit 0c
//	350
//	-1
//	true
//	false
//	Chips: 0 left @ 150c, credit 0c
//	-1
//	200
//	Juice: 5 left @ 225c, credit 0c
//	0
//	3
//
