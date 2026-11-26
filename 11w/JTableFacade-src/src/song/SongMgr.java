package song;

import java.util.List;

import facade.DataEngineImpl;
import mgr.Factory;
import mgr.Manager;
import table_demo.GUIMain;

public class SongMgr extends DataEngineImpl<Song> {
	// 테이블의 헤더 데이터 제공 부분
	String[] labels = {"랭킹", "이름", "제목", "년도", "가사"};
	public SongMgr() {
		setLabels(labels);
		setManager(new Manager<Song>());
		readAll("songs.txt");
	}
	void readAll(String filename) {
		mgr.readAll(filename, new Factory<Song>() {
			public Song create() {
				return new Song();
			}
		});
	}
	@Override
	public void addNewItem(String[] editTexts) {
		// TODO Auto-generated method stub
		Song s = new Song();
		s.set(editTexts);
		mgr.addElement(s);
	}
	public static void main(String[] args) {
		SongMgr engine = new SongMgr();
		GUIMain.startGUI(engine);
	}
}