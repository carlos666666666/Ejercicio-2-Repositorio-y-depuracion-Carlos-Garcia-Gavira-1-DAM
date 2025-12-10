package ejercicio2;

public class Card { //Al ser una variable pública y no un Main, no se puede ejecutar

	public String suit; //Los palos de la carta
	public String value; //El valor de la carta
	
	public Card (String suit, String value) {
		this.suit = suit;
		this.value = value;
	}
	
	/**
	 * Método que devuelve la carta en formato palo - valor
	 */
	public String toString () { 
		return (this.suit+"-"+this.value);
	}
}
