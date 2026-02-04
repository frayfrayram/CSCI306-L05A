package Stove;

/**
 * Burner settings, has to string
 */
enum Setting {
	OFF ("---"), LOW ("--+"), MEDIUM ("-++"), HIGH ("+++");
	private final String value;


	Setting (String aValue){
		value = aValue;
	}

	public String toString() {
		return "["+value+"]";
	}
}