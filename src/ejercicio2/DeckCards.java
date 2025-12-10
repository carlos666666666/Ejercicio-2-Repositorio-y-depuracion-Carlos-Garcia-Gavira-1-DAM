package ejercicio2;

import java.util.ArrayList;

public class DeckCards {

	public static void main(String[] args) {

		//Arrays de Strings que contienen los palos y valores, respectivamente
		String[] suits = { "Spades", "Diamonds", "Club", "Heart" };
		String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };

		ArrayList<Card> deck = new ArrayList<Card>(); //Crea una lista vacía "deck", donde guardará las cartas

		for (int i = 0; i < suits.length; i++) { //Recorre la lista de palos
			for (int j = 0; j < values.length; j++) { //Recorre la lista de valores de los palos
				Card card = new Card(suits[i], values[j]); //Da valor a una carta
				deck.add(card); //Y la añade
			}
		}

		for (int i = 0; i < deck.size(); i++) { //Recorre el mazo hecho
			int j = (int) Math.floor(Math.random() * i); //Elige una posición random "j" 
			Card tmp = deck.get(i);
			deck.set(i, deck.get(j)); //Y la intercambia por la actual "i" para barajar el mazo (desordena)
			deck.set(j, tmp);
		}

		for (int i = 0; i < 5; i++) { //Toma las primeras 5 cartas del mazo 
			System.out.println(deck.get(i)); //Muestra la mano
		}

	}

}