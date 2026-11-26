package store;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import mgr.Factory;

public class Store {
	private static Store store = null;

	private Store() {
	}

	public static Store getInstance() {
		if (store == null)
			store = new Store();
		return store;
	}

	static UserMgr userMgr = UserMgr.getInstance();
	static ItemMgr itemMgr = ItemMgr.getInstance();
	static OrderMgr orderMgr = OrderMgr.getInstance();
	Scanner scan = new Scanner(System.in);

	public void run() {
		ItemMgr.getInstance().readAll("items.txt", new Factory<Item>() {
			@Override 
			public Item create() {
				return new Item();
			}
		});
		System.out.println("\n================= 판매 상품 리스트 =================");
		itemMgr.printAll();
		UserMgr.getInstance().readAll("users.txt", new Factory<User>() {
			@Override 
			public User create() {
				return new User();
			}
		});
		OrderMgr.getInstance().readAll("order.txt", new Factory<Order>() {
			@Override 
			public Order create() {
				return new Order();
			}
		});
		System.out.println("\n================= 전체 주문 리스트 =================");
		orderMgr.printAll();
		System.out.println("\n=============== 사용자별 주문 리스트 =================");
		userMgr.printAll();
	}

	static List<String> getStringList(Scanner scan, String end) {
		List<String> strList = new ArrayList<>();
		String tmp;
		while (true) {
			tmp = scan.next();
			if (tmp.contentEquals(end))
				break;
			strList.add(tmp);
		}
		return strList;
	}

	public static boolean isNumeric(String input) {
		try {
			Double.parseDouble(input);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	public static void main(String args[]) {
		Store st = new Store();
		st.run();
	}
}
