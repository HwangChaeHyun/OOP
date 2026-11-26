import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import mgr.*;

public class Department {
	Scanner scan = new Scanner(System.in);
	ArrayList<Student> stList = new ArrayList<>();;
	static ArrayList<Lecture> lecList = new ArrayList<>();;

	void mymain() {
		readLectures();
		printLectures();
		readStudents();
		printStudents();
		searchMenu();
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

	void searchStudents() {
		String kwd;
		while (true) {
			System.out.print("키워드: ");
			kwd = scan.next();
			if (kwd.equals("end"))
				break;
			for (Student st : stList) {
				if (st.matches(kwd))
					st.print();
			}
		}
	}
	void searchLectures() {
		String kwd;
		while (true) {
			System.out.print("키워드: ");
			kwd = scan.next();
			if (kwd.equals("end"))
				break;
			for (Lecture lec : lecList) {
				if (lec.matches(kwd))
					lec.print();
			}
		}
	}

	void readLectures() {
		Scanner filein = openFile("lectures.txt");
		while (filein.hasNext()) {
			Lecture lec = new Lecture();
			lec.read(filein);
			lecList.add(lec);
		}
		filein.close();
	}

	void printLectures() {
		for (Lecture lec : lecList) {
			lec.print();
		}
	}

	void readStudents() {
		Scanner filein = openFile("students.txt");
		while (filein.hasNext()) {
			Student st = new Student();
			st.read(filein, this);
			stList.add(st);
		}
		filein.close();
	}

	void printStudents() {
		for (Student st : stList) {
			st.print();
		}
	}

	void searchMenu() {
		while (true) {
			System.out.print("(1) 과목검색  (2) 학생검색  (3) 과목별학생  (4) 요일별학생  (0) 종료");
			int menu = scan.nextInt();
			if (menu == 0) break;
			switch (menu) {
			case 1: searchLectures(); break;
			case 2: searchStudents(); break;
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
			for (Student st : stList) {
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
			for (Student st : stList) {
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

	public static Lecture findLecture(String code) {
		for (Lecture lecture : lecList) {
			if (lecture.matches(code))
				return lecture;
		}
		return null;
	}
}
