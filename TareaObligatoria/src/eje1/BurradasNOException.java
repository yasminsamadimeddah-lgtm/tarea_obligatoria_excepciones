package eje1;

public class BurradasNOException extends Exception{
	public BurradasNOException (String frase) {
		super ("Error no se permite lenguaje obsceno ( "+frase+" )");
	}
}
