package unit_6;

public class focusOnObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LightBulb Bulb1 = new LightBulb();
		
		Bulb1.turnOn();

		System.out.println(Bulb1.state);
		
		LightBulb Bulb2 = new LightBulb(); // Different object

		Bulb2.turnOff();
		
		System.out.println(Bulb2.state);
		
		LightBulb Bulb3 = Bulb2; // NOT a new object, but a reference to the "Bulb2" object
		
		Bulb3.turnOn();

		System.out.println(Bulb2.state); // As we said, it references the "Bulb2" object, so it shows Bulb2's object state

		System.out.println("==================================================================");

		Motorbike Voge625 = new Motorbike("Voge625", 64);
		
		Voge625.addMods();

		System.out.println(" Your " + Voge625.name + " has " + Voge625.hp + " hp");
		
		System.out.println("==================================================================");
		
		bikerLevel User1 = new bikerLevel("Manuel");
		
		User1.KMsRidden = 23400;
		
		User1.consultLevel();

	}

}
	
class LightBulb {
	String state = "Not defined";
	
	public void turnOn() {
		state = "Turned On";
	}
	
	public void turnOff() {
		state = "Turned Off";
	}
}

class Motorbike {
	String name;
	int hp;
	
	public Motorbike(String name, int hp) {
		this.name = name;
		this.hp = hp;
	} // Explicit constructor
	
	public Motorbike() {
		this.name = "Ninja H2R";
		this.hp = 310;
	} // Explicit constructor, this time, to have a default bike as an example for people not parsing their bikes and hp's in the app.
	
	public void addMods () {
		hp += 5;
	}
}

class bikerLevel {
	String name;
	int KMsRidden;
	
	public bikerLevel(String name) {
		this.name = name;
		this.KMsRidden = 0;
	}
		
	public void introduceKMs(int KMs) {
		if (KMs>=0) {
			KMsRidden += KMs;
		}
	}
	
	public void reduceKMs(int KMs) {  //In case there was a mistake introducing the amount of KMs.
		if (KMs>=0) {
			KMsRidden -= KMs;
		}
	}
	
	public void consultLevel() {
		System.out.println("Name = " + name);
		System.out.println("Level (KMs on the road)= " + KMsRidden + "km");
	}
	
}

