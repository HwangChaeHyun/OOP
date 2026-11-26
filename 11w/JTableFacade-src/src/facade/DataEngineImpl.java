package facade;

import java.util.List;
import mgr.Manageable;
import mgr.Manager;

public abstract class DataEngineImpl<T extends Manageable> implements IDataEngine<T> {
	String[] headers = null;
	protected Manager<T> mgr;
	public void setManager(Manager<T> mgr) {
		this.mgr = mgr;
	}
	public void setLabels(String[] headers) {
		this.headers = headers;
	}
	@Override 
	public int getColumnCount() {
		return headers.length;
	}
	// 테이블의 열 제목을 스트링 배열로 돌려줌
	public String[] getColumnNames() {		
		return headers;
	}
	@Override
	public List<T> search(String kwd) {
		if (kwd == null)
			return mgr.mList;
		return mgr.findAll(kwd);
	}
	@Override
	public void update(String[] editTexts) {
		// TODO Auto-generated method stub
		Manageable s = mgr.find(editTexts[0]);
		((UIData)s).set(editTexts);
	}
	@Override
	public void remove(String kwd) {
		// TODO Auto-generated method stub
		Manageable s = mgr.find(kwd);
		mgr.mList.remove(s);
	}
}
