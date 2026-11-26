package store;

import facade.UIData;
import java.util.Scanner;
import mgr.Manageable;

public class Item implements Manageable, UIData {
	String itemName;
	String code;
	int price;

	@Override
	public void read(Scanner scan) { // Item
		code = scan.next();
		itemName = scan.next();
		price = scan.nextInt(); // 1%
	}

	@Override
	public boolean matches(String kwd) {
		if (itemName.contains(kwd)) // ""일 때 true
			return true;
		return (kwd.length() > 2 && code.contains(kwd));
	}

	public boolean matches(String[] kwdArr) {
		for (String kwd : kwdArr) {
			if (!matches(kwd))
				return false;
		}
		return true;
	}

	@Override
	public void print() { // Item
		System.out.format("[%s] %s (%d원) ", code, itemName, price);
		System.out.println();
	}

	@Override
	public void set(String[] uitexts) {
		code = uitexts[0];
		itemName = uitexts[1];
		price = Integer.parseInt(uitexts[2]);
	}

	@Override
	public String[] getUiTexts() {
		String[] texts = new String[5];
		texts[0] = code;
		texts[1] = itemName;
		texts[2] = "" + price;
		return texts;
	}
}