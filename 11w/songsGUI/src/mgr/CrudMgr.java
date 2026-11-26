package mgr;

public class CrudMgr<T extends  Manageable & UIData> extends Manager<T> implements Crudable<T> {

	@Override
	public T add(String[] texts, Factory<T> f) {
		// TODO Auto-generated method stub
		T newElem = f.create();
		newElem.set(texts);
		return newElem;
	}

	@Override
	public T get(String kwd) {
		// TODO Auto-generated method stub
		T elem = find(kwd);
		return elem;
	}

	@Override
	public void update(T elem, String name) {
		// TODO Auto-generated method stub
		elem.setName(name);
	}

	@Override
	public boolean remove(String id) {
		// TODO Auto-generated method stub
		T elem = find(id);
		if (elem == null) return false;
		mList.remove(elem);
		return true;
	}

	@Override
	public boolean contains(String kwd) {
		// TODO Auto-generated method stub
		return find(kwd) != null;
	}

}
