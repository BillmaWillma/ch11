public class MainC1 {
    public static void main(String[] args) {
        ClickCounter door = new ClickCounter(3);
        System.out.println(door);
        door.click();
        door.click();
        System.out.println(door.getCount());
        System.out.println(door.isFull());
        door.click();
        door.click();
        System.out.println(door.isFull());
        System.out.println(door);
        door.reset();
        System.out.println(door);
        ClickCounter gym = new ClickCounter(40);
        gym.click();
        System.out.println(gym + " and " + door);
    }
}

//output:
//
//	Count: 0/3
//	2
//	false
//	true
//	Count: 3/3
//	Count: 0/3
//	Count: 1/40 and Count: 0/3
//
