package store;

import facade.DataEngineImpl;

public class UserMgr extends DataEngineImpl<User> {
	private static UserMgr mgr = null;

	private UserMgr() {
		headers = new String[3];
		String tempArr[] = { "id", "point", "wait-point" };
		for (int i = 0; i < headers.length; i++)
			headers[i] = tempArr[i];
	}

	public static UserMgr getInstance() {
		if (mgr == null)
			mgr = new UserMgr();
		return mgr;
	}

	@Override
	public void addNewRow(String[] uiTexts) {
		// TODO Auto-generated method stub
		User u = new User();
		u.set(uiTexts);
		mList.add(u);
	}
}
