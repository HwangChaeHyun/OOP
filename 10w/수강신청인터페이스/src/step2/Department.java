package step2; // 강의노트 p.7

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import mgr.Factory;
import mgr.Manageable;
import mgr.Manager;

public class Department {
	Scanner scan = new Scanner(System.in);
	//ArrayList<Student> stList = new ArrayList<>();;
	//ArrayList<Lecture> lecList = new ArrayList<>();;
	Manager stMgr = new Manager();
	static Manager lecMgr = new Manager();
	void mymain() {
		lecMgr.readAll("lectures.txt", new Factory() {
			public Manageable create() {
				return new Lecture();
			}
		});
		lecMgr.printAll();
		stMgr.readAll("student.txt", new Factory() {
			public Manageable create() {
				return new Student();
			}
		});
		stMgr.printAll();
		searchMenu();
	}
	void searchMenu() {
		while (true) {
			System.out.print("(1) 과목검색  (2) 학생검색  (3) 과목별학생  (4) 요일별학생  (0) 종료");
			int menu = scan.nextInt();
			if (menu == 0) break;
			switch (menu) {
			case 1: lecMgr.search(scan); break;
			case 2: stMgr.search(scan); break;
			case 3: searchStudentsByLec(); break;
			case 4: searchStudentsByYoil(); break;
			default: break;
			}
		}
	}
	void searchStudentsByLec() {
		while (true) {
			System.out.print("과목: ");
			String kwd = scan.next();
			if (kwd.equals("end")) break;
			Lecture lec = findLecture(kwd);
			if (lec == null) continue;
			System.out.printf("%s 수강생: ", lec.name);
			for (Manageable m: stMgr.mList) {
				Student st = (Student)m;
				if (st.containsLec(lec))
					System.out.printf("%s ", st.name);
			}
			System.out.println();
		}
	}
	void searchStudentsByYoil() {
		while (true) {
			System.out.print("요일: ");
			String kwd = scan.next();
			if (kwd.equals("end")) break;
			System.out.printf("%s 요일 수업있는 학생: ", kwd);
			for (Manageable m: stMgr.mList) {
				Student st = (Student)m;
				if (st.hasYoil(kwd))
					System.out.printf("%s ", st.name);
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Department m = new Department();
		m.mymain();
	}

	static public Lecture findLecture(String code) {
		return (Lecture)lecMgr.find(code);
	}
}