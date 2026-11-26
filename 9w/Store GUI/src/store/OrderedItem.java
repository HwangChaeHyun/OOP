package store;

import facade.UIData;
import java.util.Scanner;
import mgr.Manageable;

public class OrderedItem implements UIData, Manageable {
	Order order;
	Item item;
	int howMany;

	OrderedItem() {
	}

	OrderedItem(Order order, Item item, Scanner scan) {
		howMany = scan.nextInt();
		this.item = item;
		this.order = order;
	}

	int subTotal() {
		return item.price * howMany;
	}

    @Override
	public void print() {
		System.out.format("[%s] %d원 x %d개 = %d원\n", item.itemName, item.price, howMany, subTotal());
	}

	@Override
	public void read(Scanner scan) {
	}

	@Override
	public boolean matches(String kwd) {
		return true;
	}

	@Override
	public String[] getUiTexts() { // "주문번호", "사용자", "상품명", "개수", "소계"
		String[] texts = new String[5];
		texts[0] = "" + order.orderId;
		texts[1] = order.user.id;
		texts[2] = item.itemName;
		texts[3] = "" + howMany;
		texts[4] = "" + subTotal();
		return texts;
	}

	@Override
	public void set(String[] uitexts) {
	}
}