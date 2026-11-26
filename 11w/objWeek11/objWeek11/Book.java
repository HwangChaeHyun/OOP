package objWeek11;

import java.util.ArrayList;
import java.util.Scanner;

public class Book implements Cloneable {
	// 자료구조 생능출판 1001 2003 천인국 공용해 하상호 0 15000
	String name;
	String pub;
	String isbn;
	int year;
	ArrayList<String> authors = new ArrayList<>();
	int price;
    protected Book clone() throws CloneNotSupportedException {
    	return (Book)super.clone();
    }
	//public String toString() {
	//	return String.format("%s(%d)%s", name, year, authors);
	//}
	//public boolean equals(Object other) {
	//	return ((Book)other).isbn.equals(isbn);
	//}
	void read(Scanner scan) {
		//자료구조 생능출판 1001 2003 천인국 공용해 하상호 0 15000
		name = scan.next();
		pub = scan.next();
		isbn = scan.next();
		year = scan.nextInt();
		String token = null;
		while (true) {
			token = scan.next();
			if (token.equals("0")) break;
			authors.add(token);
		}
		price = scan.nextInt();
	}
	void print() {
		// 자료구조(생능출판/1001/2003년)[15000원] 저자:천인국 공용해 하상호
		System.out.printf("%s(%s/%s/%d년)[%d원] 저자:", 
				name, pub, isbn, year, price);
		for (String s: authors) {
			System.out.printf(" %s", s);
		}
		System.out.println();
	}
}
