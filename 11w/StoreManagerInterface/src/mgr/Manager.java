package mgr;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Manager {
	public List<Manageable> mList = new ArrayList<>();

	public Manageable find(String kwd) {
		for (Manageable m : mList)
			if (m.matches(kwd))
				return m;
		return null;
	}

	public void readAll(String filename, Factory fac) {
		// Scanner filein = openFile(filename);
		// try-with-resource 이용 - 리소스 생성과 사용부를 try로 묶고
		// 예외처리와 뒷정리까지 한번에 처리하는 구문 용법
		try (Scanner filein = new Scanner(new File(filename))) {
			Manageable m;
			while (filein.hasNext()) {
				m = fac.create();
				m.read(filein);
				mList.add(m);
			}
			filein.close();
		} catch (IOException e) {
			System.out.println(filename + ": 파일 없음");
			System.exit(0);
		} finally {
		}
	}

	public void printAll() {
		for (Manageable m : mList) {
			m.print();
		}
	}

	public void search(Scanner keyScanner) {
		String kwd;
		while (true) {
			System.out.print(">> ");
			kwd = keyScanner.next();
			if (kwd.equals("end"))
				break;
			for (Manageable m : mList) {
				if (m.matches(kwd))
					m.print();
			}
		}
	}

	public List<Manageable> findAll(String kwd) {
		List<Manageable> result = new ArrayList<>();
		for (Manageable m : mList) {
			if (m.matches(kwd))
				result.add(m);
		}
		return result;
	}

	public Scanner openFile(String filename) {
		Scanner filein = null;
		try {
			filein = new Scanner(new File(filename));
		} catch (IOException e) {
			System.out.println(filename + ": 파일 없음");
			System.exit(0);
		}
		return filein;
	}
}
