package Enum;

enum Day{
    Sunday,Monday,Tuesday,Wednesday,Thursday,Friday,Satarday;
}

public class week {
    public static void main(String[] args) {
     Day[] day=Day.values();

     for(Day d:day){
        System.out.println(d+" index at: "+d.ordinal());
     }
}
}