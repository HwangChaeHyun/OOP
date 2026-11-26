package store;

import java.util.List;

import facade.DataEngineImpl;

public class OrderedItemMgr extends DataEngineImpl<OrderedItem> {
	private static OrderedItemMgr mgr = null;

	private OrderedItemMgr() {
		headers = new String[5];
		String tempArr[] = { "주문번호", "사용자", "상품명", "개수", "소계" };
		for (int i = 0; i < headers.length; i++)
			headers[i] = tempArr[i];
	}

	public static OrderedItemMgr getInstance() {
		if (mgr == null)
			mgr = new OrderedItemMgr();
		return mgr;
	}

	List<OrderedItem> mylist;

	public void setOrder(Order order) {
		mList = order.orderedItemList;
	}

	@Override
	public void addNewRow(String[] uiTexts) {
		// TODO Auto-generated method stub
		OrderedItem oditem = new OrderedItem();
		oditem.set(uiTexts);
		mList.add(oditem);
	}
}
