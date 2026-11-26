package step2;

import java.util.ArrayList;
import java.util.Scanner;

import mgr.Manageable;

public class Student implements Manageable {
	// 201611012 김성관 2 010-9148-2689
	String id;
	String name;
	int year;
	String phone;
	ArrayList<Lecture> registeredLectures = new ArrayList<>();

	public void read(Scanner scan) {
		id = scan.next();
		name = scan.next();
		phone = scan.next();
		year = scan.nextInt();
		String code;
		Lecture lec = null;
		while (true) {
			code = scan.next();
			if (code.charAt(0) == '0')
				break;
			lec = Department.findLecture(code);  // static 메소드
			if (lec == null) continue;
			registeredLectures.add(lec);
		}
	}

	public void print() {
		System.out.printf("[%s] %s %d학년 (%s)\n", id, name, year, phone);
		for (Lecture lec : registeredLectures) {
			System.out.print('\t');
			lec.print();
		}
	}

	public boolean matches(String kwd) {
		if (kwd.length() == 1) {
			if (Character.isDigit(kwd.charAt(0)))
				return (year + "").equals(kwd);
		}
		if (kwd.length() >= 4)
			if (id.contains(kwd) || phone.contains(kwd))
				return true;
		return name.contains(kwd);
	}

	public boolean matches(String[] kwds) {
		for (String tok : kwds) {
			if (tok.charAt(0) == '-') {
				if (this.matches(tok.substring(1)))
					return false;
			} else if (!this.matches(tok))
				return false;
		}
		return true;
	}

	boolean containsLec(Lecture lec) {
		// TODO Auto-generated method stub
		return registeredLectures.contains(lec);
	}

	public boolean hasYoil(String kwd) {
		// TODO Auto-generated method stub
		for (Lecture lec: registeredLectures)
			if (lec.matches(kwd))
				return true;
		return false;
	}
}