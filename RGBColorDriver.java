public class RGBColorDriver {
	public static void main(String[] args){
		//B3a:
		
		RGBColor i = new RGBColor(255, 0, 0);
		RGBColor end = new RGBColor(0, 0, 255);

		for (int j = 0; j <= 5; j++) {
			int red = 255+j*(0 - 255)/5;
			int green = 0 + j*(0 - 0)/5;
			int blue = 0 + j*(255 - 0)/5;
			RGBColor a = new RGBColor(red, green, blue);
			System.out.println(a.toHex() + " " + a);
		}
		System.out.println();
		
		//--------------------------------------------------------------------------------------------------------------------------------------------------
        // B3b:
        //My prediction of the output of the following code:
        //rgb(200, 100, 255)
		//false
		//true
		//rgb(250, 150, 255)
		//rgb(225, 125, 255)
		//#E17DFF
		//true
        
        RGBColor c1 = new RGBColor(200, 100, 300);
		RGBColor c2 = c1;
		RGBColor c3 = new RGBColor(200, 100, 255);
		System.out.println(c1);
		System.out.println(c1 == c3);
		System.out.println(c1.equals(c3));
		c2.brighten(50);
		System.out.println(c1);
		RGBColor c4 = c1.mix(c3);
		System.out.println(c4);
		c4.inverse();
		System.out.println(c4.toHex());
		System.out.println(c1 == c2);
		System.out.println();
        
        //(1)
        //This is because c1 and c2 are aliases for the same object. In other words, c1 and c3 points to the same object (refers to the same object).
        
        //(2)
        //Using the logic from (1), c1 and c3 are different objects with different addresses, so when java does c1==c3, it compares the addresses of the two objects, which are different.
        // However, when using c1.equals(c3), java compares the actual values stored in the object, which is why it would print true.
        
        //(3)
        //The method inverse() returns a new RGBColor object instead of changing the given object. Since the new returned RGBColor object is never stored to anything, it does not have any meaning.
        
        //--------------------------------------------------------------------------------------------------------------------------------------------------
        // B3c:
        
        RGBColor teal = new RGBColor(14, 91, 102);
        RGBColor amber = new RGBColor(155, 20, 88);
        RGBColor paper = new RGBColor(242, 243, 241);
        System.out.println(darkest(teal, amber, paper));
        System.out.println(darkest(amber, teal, paper));
        System.out.println(darkest(paper, amber, teal));
        System.out.println(darkest(teal, paper, amber));
        System.out.println(darkest(paper, teal, amber));
	}
		
	public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c){
		if(Math.min(Math.min(a.brightness(), b.brightness()), Math.min(b.brightness(), c.brightness())) == a.brightness()){
			return a;
		} else if(Math.min(Math.min(a.brightness(), b.brightness()), Math.min(b.brightness(), c.brightness())) == b.brightness()){
			return b;
		} else return c;
	}
	
}
