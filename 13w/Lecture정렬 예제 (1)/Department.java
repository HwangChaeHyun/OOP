import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import mgr.Factory;
import mgr.Manageable;
import mgr.Manager;

public class Department {
	Scanner scan = new Scanner(System.in);
	static Manager<Lecture> lecMgr = new Manager<>();

	void mymain() {
		lecMgr.readAll("lectures.txt", new Factory<Lecture>() {
			@Override
			public Lecture create(Scanner scan) {
				return new Lecture();
			}
		});
		// (A) 람다 이용 방법 (참고)
		// lecMgr.readAll("lectures.txt", () -> new Lecture());
		sortMenu();
	}

	// 제너릭으로 정의, Manager로 옮길 수도 있다(매개변수 comp만 받아 mList 정렬 출력)
	<T extends Manageable> void printAllSorted(ArrayList<T> sorted, Comparator<T> comp) {
		if (comp != null)
			Collections.sort(sorted, comp);
		for (Manageable m : sorted)
			m.print();
	}

	List<String> dayOrder = List.of("월", "화", "수", "목", "금");

	void sortMenu() {
		ArrayList<Lecture> newList = new ArrayList<>(lecMgr.mList); // (B) 원본 보호
		while (true) {
			System.out.print("(1) 입력순  (2) 코드순  (3) 이름순  (4) 요일순  (0) 종료");
			int menu = scan.nextInt();
			if (menu == 0)
				break;
			switch (menu) {
				case 1 -> printAllSorted(newList, null);
				case 2 -> printAllSorted(newList,
						new Comparator<Lecture>() { // 자체 Comparable이 아닐 때
							@Override
							public int compare(Lecture o1, Lecture o2) {
								return o1.code.compareTo(o2.code);
							}
						});
				// (C) 자체 Comparable을 쓰는 경우
				// case 2 -> printAllSorted(newList, Comparator.naturalOrder());
				case 3 -> printAllSorted(newList,
						new Comparator<Lecture>() {
							@Override
							public int compare(Lecture o1, Lecture o2) {
								return o1.name.compareTo(o2.name);
							}
						});

				case 4 -> printAllSorted(newList,
						new Comparator<Lecture>() {
							@Override
							public int compare(Lecture o1, Lecture o2) {
								return o1.day.compareTo(o2.day);
								// (D) 월화수목금 순서로 비교하려면...
								// 무명클래스 안에서 쓰는 외부변수(dayOrder)는 final이거나 불변이어야 함
								// int res = Integer.compare(dayOrder.indexOf(o1.day),
								// dayOrder.indexOf(o2.day));
								// if (res != 0) return res; // 같은 요일 시간 비교
								// return o1.time.compareTo(o2.time);
							}
						});

				default -> System.out.println("잘못된 메뉴 번호입니다.");
			}
			if (menu < 1 || menu > 4)
				break;
		}
	}

	public static void main(String[] args) {
		Department m = new Department();
		m.mymain();
	}
}
/*
 * (E) 람다와 Comparator.comparing 을 이용하는 방법 (참고)
 * case 2 -> printAllSorted(lecMgr.mList, Comparator.comparing(o -> o.code));
 * case 3 -> printAllSorted(lecMgr.mList, Comparator.comparing(o -> o.name));
 * case 4 -> printAllSorted(lecMgr.mList, Comparator.comparing(o -> o.day));
 */
/*
 * (F) 람다와 스트림의 체이닝 방식 (참고)
 * case 2 -> Comparator.comparingInt((Lecture o) -> dayOrder.indexOf(o.day))
 * .thenComparingInt(o -> o.time)
 */
