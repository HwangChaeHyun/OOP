package store;

import java.util.Scanner;

import mgr.Factory;
import mgr.Manageable;
import mgr.Manager;

public class Store {

	static Manager userMgr = new Manager();
	static Manager itemMgr = new Manager();
	static Manager orderMgr = new Manager();
	Scanner kbscan = new Scanner(System.in);

	// 싱글톤 패턴 - 전체 프로젝트에서 스토어 객체가 하나만 생성되는 것을 보장,
	// 이 스토어 객체를 접근할 수 있게 한다
	static private Store store;

	private Store() {
	};

	public static Store GetInstance() {
		if (store == null) {
			store = new Store();
		}
		return store;
	}

	public void run() {
		// 람다를 이용해서 메소드 한개인 인터페이스 구현 넘기기
		itemMgr.readAll("items.txt", () -> new Item());
		System.out.println("\n================= 판매 상품 리스트 =================");
		itemMgr.printAll();
		userMgr.readAll("users.txt", new Factory() {
			@Override
			public Manageable create() {
				return new User();
			}
		});
		orderMgr.readAll("order.txt", new Factory() {
			@Override
			public Manageable create() {
				return new Order();
			}
		});
		System.out.println("\n================= 전체 주문 리스트 =================");
		orderMgr.printAll();
		System.out.println("\n=============== 사용자별 주문 리스트 =================");
		userMgr.printAll();
		runMenu();
	}

	void runMenu() {
		Outer: while (true) {
			IO.print("(1) 상품별 매출액  (2) 사용자 결재처리  (3) 기간 주문 검색 (4) 사용자매출전체  (5) 종료 ");
			int menu = kbscan.nextInt();
			switch (menu) {
				case 1 -> showItemTotal();
				case 2 -> userPay();
				case 3 -> dueSales();
				case 4 -> userMgr.printAll();
				default -> {
					break Outer;
				}
			}
		}
	}

	void showItemTotal() {
		for (Manageable m : itemMgr.mList) {
			Item item = (Item) m;
			int sum = 0;
			for (Manageable om : orderMgr.mList) {
				Order o = (Order) om;
				sum += o.salesOfItem(item);
			}
			if (sum > 0) {
				item.print(false);
				IO.println("\t\t판매총계 %d개 %d원".formatted(sum / item.price, sum));
			}
		}
	}

	void userPay() {
		IO.print("아이디: ");
		String id = kbscan.next();
		User u = (User) userMgr.find(id);
		IO.print("%d건 미결재 (총액: %d원) 결재하시겠습니까? ".formatted(u.ccUnpayed(), u.totalUnpayed()));
		id = kbscan.next();
		if (id.equals("y")) {
			u.payDone();
			IO.println("결재 완료. 감사합니다.");
		}
	}

	void dueSales() {

	}

	public static void main(String args[]) {
		store = new Store();
		store.run();
	}
}
