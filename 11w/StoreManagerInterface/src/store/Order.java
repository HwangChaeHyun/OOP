package store;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import mgr.Manageable;

public class Order implements Manageable {
	int orderId;
	User user;
	String date;
	boolean payed;
	int point;
	List<OrderedItem> orderedItemList = new ArrayList<>();

	@Override
	public void read(Scanner scan) {
		// 3 park 20201010 O F3124 3 F3223 1 0
		orderId = scan.nextInt();
		String userId = scan.next();
		date = scan.next();
		// payed = (scan.next().charAt(0) == 'O');
		Item item;
		String code;
		while (true) {
			code = scan.next();
			if (code.contentEquals("0"))
				break;
			item = (Item) Store.itemMgr.find(code);
			if (item == null) {
				System.out.println("해당 코드 상품 없음: " + code);
				scan.nextInt();
				continue;
			}
			IO.println(item.itemName);
			OrderedItem od = new OrderedItem(item);
			od.read(scan);
			orderedItemList.add(od);
		}
		int sum = subTotal();
		point += sum / 1000;
		user = (User) Store.userMgr.find("" + userId);
		if (user == null) {
			System.out.println("사용자 아이디 없음: " + userId);
			return;
		}
		user.addOrder(this);
	}

	@Override
	public boolean matches(String kwd) {
		if (kwd.length() == 0)
			return true;
		if (("" + orderId).equals(kwd))
			return true;
		if (date.contentEquals(kwd))
			return true;
		for (OrderedItem od : orderedItemList)
			if (od.matches(kwd))
				return true;
		return (user.id.contentEquals(kwd));
	}

	public boolean matches(String[] kwdArr) {
		for (String kwd : kwdArr) {
			if (!matches(kwd))
				return false;
		}
		return true;
	}

	@Override
	public void print() {
		print(true);
	}

	void print(boolean bDetail) { // Order
		System.out.format("[주문아이디:%2d] (%s) 사용자: %s - 포인트: %d점 ",
				orderId, date, user.id, point);
		if (!payed)
			System.out.printf(" (결재대기)");
		if (!bDetail) {
			IO.println("%d개 상품 (%d원) ".formatted(orderedItemList.size(), subTotal()));
			return;
		}
		System.out.println();
		for (OrderedItem od : orderedItemList) {
			System.out.print("\t");
			od.print();
		}
	}

	// 이 주문에 속한 주문 항목의 총합을 반환
	int subTotal() {
		int sum = 0;
		for (OrderedItem od : orderedItemList)
			sum += od.subTotal();
		return sum;
	}

	// 주어진 아이템에 대해 이 주문 항목에 포함된 매출 합을 반환
	int salesOfItem(Item item) {
		int total = 0;
		for (OrderedItem od : orderedItemList)
			if (od.item.matches(item.code))
				total += od.subTotal();
		return total;
	}
}