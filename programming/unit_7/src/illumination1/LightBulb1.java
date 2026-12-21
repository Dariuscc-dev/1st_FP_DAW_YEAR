package illumination1;

public class LightBulb1 {
	private String state = "Not defined";

	public void turnOn() {
		state = "Turned On";
	}

	public void turnOff() {
		state = "Turned Off";
	}
	
	public void showState() {
		System.out.println(state);
	}
}
