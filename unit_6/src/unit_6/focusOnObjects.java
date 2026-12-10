package unit_6;

public class focusOnObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		lightBulb Bulb1 = new lightBulb();
		
		Bulb1.turnOn();

		System.out.println(Bulb1.state);
		
		lightBulb Bulb2 = new lightBulb();

		Bulb2.turnOff();
		
		System.out.println(Bulb2.state);
		
	}

}
	
class lightBulb {
	String state;
	
	public void turnOn() {
		state = "Turned On";
	}
	
	public void turnOff() {
		state = "Turned Off";
	}
}
