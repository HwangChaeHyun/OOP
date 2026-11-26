package store;

import facade.DataEngineImpl;

public class ItemMgr extends DataEngineImpl<Item> {
	private static ItemMgr itemMgr = null;

	private ItemMgr() {
		headers = new String[3];
		headers[0] = "name";
		headers[1] = "code";
		headers[2] = "price";
	}

	public static ItemMgr getInstance() {
		if (itemMgr == null)
			itemMgr = new ItemMgr();
		return itemMgr;
	}

	@Override
	public void addNewRow(String[] uiTexts) {
		Item item = new Item();
		item.set(uiTexts);
		mList.add(item);
	}
}
