package week5;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Bookstore {
	Scanner scan = new Scanner(System.in);
	ArrayList<Book> bookList = new ArrayList<>();

	void mymain() {
		readAllBooks("book.txt");
		printAllBooks();
		searchMenu();
	}

	void searchMenu() {
		while (true) {
			IO.print("\n검색어 입력 (end: 종료): ");
			String kwd = scan.nextLine();

			if (kwd.equals("end"))
				break;
			boolean found = false;

			for (Book b : bookList) {
				if (b.matches(kwd)) {
					b.print();
					found = true;
				}
			}

			if (!found) {
				IO.println("검색 결과가 없습니다.");
			}
		}
	}

	void printAllBooks() {
		for (Book b : bookList)
			b.print();
	}

	void readAllBooks(String filename) {
		Scanner filein = openFile(filename);
		Book b = null;
		while (filein.hasNext()) {
			b = new Book();
			b.read(filein);
			;
			bookList.add(b);
		}
		filein.close();
	}

	Scanner openFile(String filename) {
		Scanner filein = null;
		try {
			filein = new Scanner(new File(filename));
		} catch (IOException e) {
			System.out.printf("파일 오픈 실패: %s\n", filename);
			throw new RuntimeException(e);
		}
		return filein;
	}

	public static void main(String[] args) {
		Bookstore store = new Bookstore();
		store.mymain();
	}

}
