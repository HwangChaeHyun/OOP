package store;

import facade.DataEngineImpl;

public class OrderMgr extends DataEngineImpl<Order> {
	private static OrderMgr mgr = null;

	private OrderMgr() {
		headers = new String[5];
		String tempArr[] = { "주문번호", "고객아이디", "날짜", "결재여부", "포인트" };
		for (int i = 0; i < headers.length; i++)
			headers[i] = tempArr[i];
	}

	public static OrderMgr getInstance() {
		if (mgr == null)
			mgr = new OrderMgr();
		return mgr;
	}

	public Order getOrder(int index) {
		return (Order) mList.get(index);
	}

	@Override
	public void addNewRow(String[] uiTexts) {
		// TODO Auto-generated method stub
		Order od = new Order();
		od.set(uiTexts);
		mList.add(od);
	}
}
