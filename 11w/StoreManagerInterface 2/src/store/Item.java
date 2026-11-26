package store;

import java.util.Scanner;
import mgr.Manageable;

public class Item implements Manageable {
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
		if (kwd.length() > 2 && code.contains(kwd))
			return true;
		return false;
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
	public void print(boolean lnEnd) { // Item
		if (!lnEnd)
			System.out.format("[%s] %s (%d원) ", code, itemName, price);
		else print();
	}
}