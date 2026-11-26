package list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

// ArrayList 대신 List 클래스를 이용한 구현
public class CardDeal {
	Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		CardDeal deal = new CardDeal();
		deal.run();
	}

	void run() {
		System.out.print("인원: ");
		int numHands = scan.nextInt();
		System.out.print("일인당카드수: ");
		int cardsPerHand = scan.nextInt();
		// 정상적인 52장 카드 묶음을 만든다
		String[] suit = new String[] { "♤", "♡", "◇", "♧" };
		String[] rank = new String[] { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K" };
		List<String> deck = new ArrayList<String>();
		for (int i = 0; i < suit.length; i++)
			for (int j = 0; j < rank.length; j++)
				deck.add(suit[i] + rank[j]);
		System.out.println(deck);
		// 카드 묶음을 섞는다.
		Collections.shuffle(deck);
		if (numHands * cardsPerHand > deck.size()) {
			System.out.println("Not enough cards.");
			return;
		}
		for (int i = 0; i < numHands; i++)
			System.out.println(dealHand(deck, cardsPerHand));
	}

	public <E> List<E> dealHand(List<E> deck, int n) {
		int deckSize = deck.size();
		List<E> handView = deck.subList(deckSize - n, deckSize);
		List<E> hand = new ArrayList<E>(handView);
		handView.clear();
		return hand;
	}
}