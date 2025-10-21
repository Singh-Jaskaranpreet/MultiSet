package pobj.multiset;

public class InvalidMultiSetFormat extends Exception{
	
	private static final long serialVersionUID = -2038933171523275896L;

	public InvalidMultiSetFormat(String message) {
		super(message);
	}
	
	public InvalidMultiSetFormat(String message, Throwable cause) {
		super(message, cause);
	}
	
}
