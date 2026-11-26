package store;

import java.util.ArrayList;
import java.util.Scanner;

import mgr.Manageable;

public class User implements Manageable {
	String id;
	String pwd;
	int point;
	int waitPoint;
	ArrayList<Order> myOrderList = new ArrayList<>();

	@Override
	public void read(Scanner scan) { // Student
		id = scan.next();
		pwd = scan.next();
		point = scan.nextInt(); // 0.1%
	}

	@Override
	public boolean matches(String kwd) {
		if (kwd.length() == 0)
			return true;
		if (id.equals(kwd))
			return true;
		for (Order od : myOrderList)
			if (od.matches(kwd)) // 주문id에만 매치
				return true;
		return false;
	}

	@Override
	public void print() {
		System.out.format("[%s] (%d점) ", id, point);
		if (waitPoint > 0)
			System.out.printf(" 미결재: %d점", waitPoint);
		IO.println("  주문 %d건".formatted(myOrderList.size()));
		for (Order od : myOrderList) {
			System.out.print("   ");
			od.print(false);
		}
	}

	void addOrder(Order od) {
		myOrderList.add(od);
		if (od.payed)
			point += od.point;
		else
			waitPoint += od.point;
	}

	void payDone(Order od) {
		if (od.payed)
			return;
		od.payed = true;
		point += od.point;
		waitPoint -= od.point;
	}

	void payDone() {
		for (Order od : myOrderList)
			payDone(od);
	}

	int totalUnpayed() {
		int sum = 0;
		for (Order od : myOrderList)
			if (!od.payed)
				sum += od.subTotal();
		return sum;
	}

	int ccUnpayed() {
		int cc = 0;
		for (Order od : myOrderList)
			if (!od.payed)
				cc++;
		return cc;
	}
}