package objWeek11;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Bookstore {
	Scanner scan = new Scanner(System.in);
	ArrayList<Book> bookList = new ArrayList<>();

	void mymain() {
		readAllBooks();
		//printAllBooks();
		testClone();
		//testEquals();
		testInteger();
		scan.close();
	}

	void testClone() {
		Book cloned = null;
		try {
			cloned = bookList.get(0).clone();
		} catch (CloneNotSupportedException e) {
			throw new RuntimeException(e);
		}
		cloned.name = cloned.name + "2";
		bookList.add(cloned);
		cloned.authors.add("EJLEE");
		printAllBooks();
	}
	// 10번째 책의 참조로 그 책의 위치 인덱스를 돌려받는다
	// Book의 toString()을 추가한 후 변화를 확인하세요.
	// Book의 equals()을 추가한 후 변화를 확인하세요.
	void testEquals() {
		Book b10 = bookList.get(10);
		int index = bookList.indexOf(b10);
		System.out.printf("\n10번째 책 %s\n", bookList.get(index));
	}
	
	void testInteger() {
		int n = 10;
		Integer N = n;
		System.out.println("Integer N = " + System.identityHashCode(N));
		N++;
		System.out.println("After N++, Integer N = " + System.identityHashCode(N));
		Integer N2 = N;
		System.out.println("After N2=N, Integer N2 = " + System.identityHashCode(N2));
		N2 = N + N2;
		System.out.println("After N2=N+N2, Integer N2 = " + System.identityHashCode(N2));
	}
	void readAllBooks() {
		Scanner filein = openFile("book.txt");
		while (filein.hasNext()) {
			Book b = new Book();
			b.read(filein);
			bookList.add(b);
		}
	}
	void printAllBooks() {
		for (Book b: bookList)
			b.print();
	}

	Scanner openFile(String filename) {
		Scanner filein = null;
		try {
			filein = new Scanner(new File(filename));
		} catch (IOException e) {
			System.out.println("파일 입력 오류");
			System.exit(0);
		}
		return filein;
	}
	public static void main(String[] args) {
		Bookstore store = new Bookstore();
		store.mymain();
	}

}
