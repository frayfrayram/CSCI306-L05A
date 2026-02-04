package Stove;

/**
 * Burner class that increases and decreases in temperature based off settings
 */
public class Burner {
    public final static int TIME_DURATION = 2;

    public enum Temperature {COLD, WARM, HOT, BLAZING}

    private Temperature myTemperature;
    private Setting mySetting;
    private int timer;

    /**
     * Create a new burner that can get hot and cold
     */
    public Burner() {
        myTemperature = Temperature.COLD;
        mySetting = Setting.OFF;
    }


    // had to look up a switch statement, so this might be whack idk :)
    // You all good lol

    /**
     * Increase temperature by one until at max
     */
    public void plusButton() {
        timer = TIME_DURATION;
        switch (mySetting) {
            case OFF -> mySetting = Setting.LOW;
            case LOW -> mySetting = Setting.MEDIUM;
            case MEDIUM -> mySetting = Setting.HIGH;
        }
    }

    /**
     * Decrease temperature by one until at min
     */
    public void minusButton() {
        timer = TIME_DURATION;
        switch (mySetting) {
            case LOW -> mySetting = Setting.OFF;
            case MEDIUM -> mySetting = Setting.LOW;
            case HIGH -> mySetting = Setting.MEDIUM;
        }
    }

    /**
     * This is just a helper function I use to get the index of an enum value in an enum
     * @param element Element to find
     * @param array Array to find the element in
     * @return Index of the element in the array
     * @param <T> The type of the value in the array
     */
    private static <T> int indexOf(T element, T[] array) {
        for (int i = 0; i < array.length; i++)
            if (array[i] == element)
                return i;
        return -1;
    }

    /**
     * Pass the time, will eventually change the temperature
     */
    public void updateTemperature() {
        timer -= 1;
        Temperature[] temps = Temperature.values();
        Setting[] settings = Setting.values();
        // I am turing all the enums to their index because it is easier to manipulate than switch statements
        int currentTemp = indexOf(myTemperature, temps);
        int currentSetting = indexOf(mySetting, settings);

        if (timer <= 0 && currentTemp != currentSetting) {
            timer = TIME_DURATION;
            // Increase temperature by one if it's less than the setting, decease if greater
            myTemperature = temps[Math.clamp(currentTemp + (currentTemp < currentSetting ? 1 : -1), 0, temps.length - 1)];
        }
    }

    /**
     * @return Current temperature of the burner
     */
    public Temperature getTemperature() {
        return myTemperature;
    }

    /**
     * Helper function that gets the needed string for each enum value
     * @return String translation
     */
    private String translateTemperature() {
        return switch (myTemperature) {
            case COLD -> "cooool";
            case WARM -> "warm";
            case HOT -> "CAREFUL";
            case BLAZING -> "VERY HOT! DON'T TOUCH";
        };
    }

    /**
     * Prints out a pretty version of what the burner is doing
     */
    public void display() {
        String sb = mySetting.toString() +
                "....." +
                translateTemperature();
        System.out.println(sb);
    }
}
