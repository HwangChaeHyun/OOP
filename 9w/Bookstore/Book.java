package week5;

import java.util.ArrayList;
import java.util.Scanner;

public class Book {
	// 자료구조 생능출판 1001 2003 천인국 공용해 하상호 0 15000
	String name;
	String pub;
	String isbn;
	int year;
	ArrayList<String> authors = new ArrayList<>();
	int price;

	void read(Scanner scan) {
		name = scan.next();
		pub = scan.next();
		isbn = scan.next();
		year = scan.nextInt();
		String token = null;
		while (true) {
			token = scan.next();
			if (token.equals("0"))
				break;
			authors.add(token);
		}
		price = scan.nextInt();
	}

	void print() {
		// 자료구조(생능출판/1001/2003년)[15000원] 저자:천인국 공용해 하상호
		System.out.printf("%s(%s/%s/%d년)[%d원] 저자:",
				name, pub, isbn, year, price);
		for (String s : authors) {
			System.out.printf(" %s", s);
		}
		System.out.println();
	}

	// 제목, 출판사, ISBN, 저자 검색
	boolean matches(String kwd) {
		if (kwd.length() == 0)
			return false;
		if (name.contains(kwd))
			return true;
		if (pub.contains(kwd))
			return true;
		if (isbn.contains(kwd))
			return true;
		if (("" + year).contentEquals(kwd))
			return true;
		if (("" + price).contentEquals(kwd))
			return true;
		for (String author : authors) {
			if (author.contains(kwd))
				return true;
		}
		return false;
	}

}
