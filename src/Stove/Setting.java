package Stove;

enum Setting {
	OFF ("Off"), LOW ("Low"), MEDIUM ("Medium"), HIGH ("High");
	private String value;
	
	
	Setting (String aValue){
		value = aValue;
	}
	
	public String toString() {
		return value;
	}
}