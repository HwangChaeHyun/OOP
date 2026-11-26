package store;

import java.util.Scanner;

// 주문 항목을 나타내는 클래스
// 3 park 20201010 O F3124 3 F3223 1 0
// 상품코드와 개수에 대응하는 클래스 - 주문 내에 주문항목이 여러 개 들어감
public class OrderedItem {

	Item item;
	int howMany;

	public OrderedItem(Item item1) {
		item = item1;
	}

	int subTotal() {
		return item.price * howMany;
	}

	void print() {
		System.out.format("[%s] %d원 x %d개 = %d원\n", item.itemName, item.price, howMany, subTotal());
	}

	void read(Scanner scan) {
		howMany = scan.nextInt();
	}

	boolean matches(String kwd) {
		return item.matches(kwd);
	}
}