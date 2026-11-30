// B2a:
// My prediction of the print is gonna be as follows:
// Bolt at (5, 7) facing N
// Bold at (-5, 7) facing W
// 12
// 17

public class RobotDriver {
    public static void main(String[] args) {
        Robot r = new Robot("Bolt", 2, 3);
        r.forward(4);
        r.turnRight();
        r.forward(3);
        r.turnRight();
        r.turnRight();
        r.turnRight();
        System.out.println(r);
        r.turnLeft();
        r.forward(10);
        Robot s = new Robot("Volt", 0, 0);
        System.out.println(r);
        System.out.println(r.distanceTo(s));
        System.out.println(r.getDistanceTravelled());
        // Checked B2a: all correct

        //----------------------------------------------------------------------------------------------------------------------------------
        // B2b:

        System.out.println();
        for (int i = 1; i <= 4; i++) {
            s.forward(5);
            s.turnRight();
        }
        System.out.println("Volt distance travelled: " + s.getDistanceTravelled());

        //----------------------------------------------------------------------------------------------------------------------------------
        // B2c:
        
        Robot t = new Robot("Trian",1, 1);
        
       
        
    }
 public static void moveTo(Robot r, int targetX, int targetY){
			String heading = t.getHeading();
			if(heading.equals("E")){
				r.turnLeft();
			}else if(heading.equals("S")){
				r.turnLeft();
				r.turnLeft();
			}else if(heading.equals("W")){
				r.turnRight();
			}else {}
			
			x = r.getX();
			int distanceX = targetX-x;
			if(distanceX>0){
				r.turnRight();
				r.forward(distanceX);
				r.turnLeft();
			} else if (distanceX<0){
				r.turnLeft();
				r.forward(0-distanceX);
				r.turnRight();
			}
			
			int y = r.getY;
			if(distanceY>0){
				r.forward(distanceY);
			} else if (distanceX<0){
				r.turnLeft();
				r.turnLeft();
				r.forward(0-distanceY);
				r.turnRight();
				r.turnRight();
			}
		}
}
