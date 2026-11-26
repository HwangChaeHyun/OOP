package student;

import facade.DataEngineImpl;
import mgr.Factory;
import mgr.Manager;
import song.SongMgr;
import table_demo.GUIMain;

public class StudentMgr extends DataEngineImpl<Student> {
	// 테이블의 헤더 데이터 제공 부분
	String[] labels = {"학번", "이름", "전화번호", "학년"};
	public StudentMgr() {
		setLabels(labels);
		setManager(new Manager<Student>());
		readAll("student.txt");
	}
	void readAll(String filename) {
		mgr.readAll(filename, new Factory<Student>() {
			public Student create() {
				return new Student();
			}
		});
	}
	@Override
	public void addNewItem(String[] editTexts) {
		// TODO Auto-generated method stub
		Student s = new Student();
		s.set(editTexts);
		mgr.addElement(s);
	}
	public static void main(String[] args) {
		StudentMgr engine = new StudentMgr();
		GUIMain.startGUI(engine);
	}
}
