package store;

import java.util.ArrayList;
import java.util.Scanner;

import facade.UIData;
import mgr.Manageable;

public class User implements Manageable, UIData {
	String id;
	String pwd;
	int point;
	int waitPoint;
	ArrayList<Order> myOrderList = new ArrayList<>();

	public void read(Scanner scan) { // Student
		id = scan.next();
		pwd = scan.next();
		point = scan.nextInt(); // 0.1%
	}

	void addOrder(Order od) {
		myOrderList.add(od);
		if (od.payed)
			point += od.point;
		else
			waitPoint += od.point;
	}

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

	public void print() {
		System.out.format("[%s] (%d점) ", id, point);
		if (waitPoint > 0)
			System.out.printf(" 결재대기: %d점", waitPoint);
		System.out.println();
		for (Order od : myOrderList) {
			System.out.print("   ");
			od.print(false);
		}
	}

	@Override
	public void set(String[] uitexts) {
		// TODO Auto-generated method stub
		id = (String) uitexts[0];
		pwd = (String) uitexts[1];
		point = Integer.parseInt(uitexts[2]);
		waitPoint = Integer.parseInt(uitexts[3]);
	}

	@Override
	public String[] getUiTexts() {
		// TODO Auto-generated method stub
		String[] texts = new String[5];
		texts[0] = id;
		texts[1] = pwd;
		texts[2] = "" + point;
		texts[3] = "" + waitPoint;
		return texts;
	}
}