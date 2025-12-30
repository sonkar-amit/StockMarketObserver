package interview.test;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class StockMarketObserver {

	public static void main(String[] args) {
		Monitor monitor1 = new Monitor(1);
		Monitor monitor2 = new Monitor(2);
		MonitorController.addObesrver(monitor1);
		MonitorController.addObesrver(monitor2);
		
		Stock stock1 = new Stock(1, 10);
		Stock stock2 = new Stock(2, 15);
		
		List<Stock> s = new LinkedList<Stock>();
		s.add(stock1);
		s.add(stock2);
		
		MonitorController.display(s);
		
		stock1.update(7);
	}
}

class Stock {
	private int id;
	private int price;
	
	Stock(int id, int price) {
		this.id = id;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public int getPrice() {
		return price;
	}
	
	public void update(int price) {
		System.out.println("The stock id: "+this.id+" price changed from: "+this.price+" to: "+price);
		MonitorController.notify(id, price);
	}
	
	public boolean equals(Object o) {
		if(o instanceof Stock) {
			Stock s = (Stock) o;
			
			return s.id == this.id;
		}
		
		return false;
	}
}

class Monitor {
	private int id;
	private List<Stock> stocks;
	
	Monitor(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}
	
	public void display(List<Stock> stockList) {
		this.stocks = stockList;
		this.stocks.forEach(s -> {
			System.out.println("Stock id: "+s.getId()+ " price: "+s.getPrice());
		});
	}
	
	public void alert(Stock s) {
		System.out.println("!----[ALERT] Stock price changed-----");
		
		this.stocks.remove(s);
		this.stocks.add(s);
		
		System.out.println("-------Updated Display-----");
		display(this.stocks);
	}
	
	public boolean equals(Object o) {
		if(o instanceof Monitor) {
			Monitor s = (Monitor) o;
			
			return s.id == this.id;
		}
		
		return false;
	}
}

class MonitorController {
	private static Set<Monitor> observerList = new LinkedHashSet<Monitor>();;
	
	public static void addObesrver(Monitor m) {
		observerList.add(m);
	}
	
	public static void removeObserver(Monitor m) {
		observerList.remove(m);
	}
	
	public static void notify(int id, int price) {
		if(observerList.isEmpty()) {
			throw new IllegalArgumentException("There are no observer registered.");
		}
		
		System.out.println("Notifying all registered monitors");
		observerList.forEach( monitor -> {
			System.out.println("------Monitor "+monitor.getId()+" Display------");
			monitor.alert(new Stock(id, price));
		});
	}
	
	public static void display(List<Stock> stocks) {
		if(observerList.isEmpty()) {
			throw new IllegalArgumentException("There are no observer registered.");
		}
		
		observerList.forEach( monitor -> {
			System.out.println("------Monitor "+monitor.getId()+" Display------");
			monitor.display(stocks);
		});
	}
}

