package list;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// 스트링 리스트, shuffle, 한줄에 5개씩 출력하기
public class Shuffle {
	public static void main(String[] args) {
		Shuffle sh = new Shuffle();
		sh.run();
	}

	void run() {
		List<String> list = new ArrayList<String>();
		Scanner filein = openFile("jobs.txt");
		while (filein.hasNext()) {
			String word = filein.next();
			String[] tokens = word.split("[',.?\"]");
			for (String tok : tokens) {
				if (list.contains(tok) || tok.length() == 0)
					continue;
				list.add(tok);
			}
		}
		printNWords(list, 5);
		System.out.println("\n================ SORT ======================");
		Collections.sort(list);
		printNWords(list, 5);
		System.out.println("\n================ SHUFFLE ======================");
		Collections.shuffle(list, new Random());
		printNWords(list, 5);
	}

	void printNWords(List<String> list, int n) {
		int i = 0;
		for (String w : list) {
			System.out.print("  " + w);
			if (i % n == n - 1)
				System.out.println();
			i++;
		}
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

}