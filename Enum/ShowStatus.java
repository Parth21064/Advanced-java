package Enum;

enum Status{
    VeryPoor(100),Poor(150),MiddleClass(300),Rich(10000),VeryRich(50000);

    private int income;

    Status(int income){
        this.income=income;
    }

    public int getIncome() {
        return income;
    }

    public void setIncome(int income) {
        this.income = income;
    }
}

public class ShowStatus {
    public static void main(String[] args) {
        Status[] people=Status.values();
        for(Status st:people){
            if (st.getIncome()>=500) {
                System.out.println("Pass will be available");
            }
            else
            System.out.println("Passes aren't available!!");
        }
    }
}
