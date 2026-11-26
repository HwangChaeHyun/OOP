package step2;

import java.util.Scanner;

import mgr.Manageable;

public class Lecture implements Manageable {
	// DD746 창의기초설계 1 월 123
	String code;
	String name;
	int year;
	String day;
	String time;

	public void read(Scanner scan) {
		code = scan.next();
		name = scan.next();
		year = scan.nextInt();
		day = scan.next();
		time = scan.next();
	}

	public void print() {
		System.out.printf("[%s] %s %d학년 (%s요일 %s교시)\n", code, name, year, day, time);
	}

	public boolean matches(String kwd) {
		if (code.equals(kwd))
			return true;
		if (name.contains(kwd))
			return true;
		if (kwd.length() == 1 && ("" + year).equals(kwd))
			return true;
		if (day.equals(kwd))
			return true;
		if (time.equals(kwd))
			return true;
		return false;
	}
}
