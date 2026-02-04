package Stove;


public class burner {
	public enum Temperature {BLAZING, HOT, WARM, COLD};
	private Temperature myTemperature;
	private Setting mySetting;
	public int timer;
	public final static int TIME_DURATION = 2;
	// initialize all our class variables
	
	public burner () {
		myTemperature = Temperature.COLD;
		mySetting = Setting.OFF;
		// constructor for burner
	}
	

	// had to look up a switch statement, so this might be whack idk :)
	public void plusButton(Setting mySetting) {
		switch(mySetting) {
			case OFF:
				mySetting = Setting.LOW;
				timer = TIME_DURATION;
				break;
			case LOW:
				mySetting = Setting.MEDIUM;
				timer = TIME_DURATION;
				break;
			case MEDIUM:
				mySetting = Setting.HIGH;
				timer = TIME_DURATION;
				break;
			case HIGH:
				timer = TIME_DURATION;
				break;
			//if mySetting < HIGH, go up a notch
		}
	}
	
	
	public void minusButton(Setting mySetting) {
		switch(mySetting) {
			case HIGH:
				mySetting = Setting.MEDIUM;
				timer = TIME_DURATION;
				break;
			case MEDIUM:
				mySetting = Setting.LOW;
				timer = TIME_DURATION;
				break;
			case LOW:
				mySetting = Setting.OFF;
				timer = TIME_DURATION;
				break;
			case OFF:
				timer = TIME_DURATION;
				break;
			//if mySetting > LOW, go down a notch
		}
	}
	
	
	public void updateTemperature() {
		timer -= 1;
		switch(myTemperature) {
			case BLAZING: myTemperature = Temperature.HOT;
				break;
			case HOT: myTemperature = Temperature.WARM;
				break;
			case WARM: myTemperature = Temperature.COLD;
				break;
			case COLD: break;
		}
	}
	
	
	public void display() {
		
	}
	
	
}
