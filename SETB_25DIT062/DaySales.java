class DaySales{

    private int billCount=0;
    private int totalAmount = 0;
    public synchronized int issueBill(int amount){
        billCount++;
        totalAmount += amount;

        return billCount;
    }

    public synchronized int getBillCount(){
        return billCount;
    }
public synchronized int getTotal(){
        return totalAmount;
    }
}
abstract class Counter extends Thread{
    protected DaySales sales;
    protected String counterName;
    protected int charge;
    Counter(DaySales sales, String name, int charge){
        this.sales= sales;
        this.counterName = name;
        this.charge = charge;
    }

    public void run(){

        int[] prices ={300, 250, 150};
        String[] items ={"Pizza","Pasta","Soup"};

        for (int i = 0; i < items.length; i++) {

            int amount = prices[i] + charge;

            int billNo = sales.issueBill(amount);

            System.out.println(
                counterName + " | " +
                items[i] + " | Amount: Rs." +
                amount + " | Bill No: " + billNo
            );
        }
    }
}
class DineInCounter extends Counter {

    DineInCounter(DaySales sales) {
        super(sales, "Dine-In", 20);
    }
}
class OnlineCounter extends Counter {

    OnlineCounter(DaySales sales) {
        super(sales, "Online", 40);
    }
}
public class Main {

    public static void main(String[] args) {

        DaySales sales = new DaySales();

        DineInCounter dineIn = new DineInCounter(sales);
        OnlineCounter online = new OnlineCounter(sales);
        dineIn.start();
        online.start();

        try {
            dineIn.join();
            online.join();
        } 
        catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("\n Final Sales:");

        System.out.println("Total Bills: " +
            sales.getBillCount());

        System.out.println("Total Sales: Rs." +
            sales.getTotal());
    }
}