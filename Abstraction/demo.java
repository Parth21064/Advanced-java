package Abstraction;


// TODO: Create an interface called Machine with one method: String start()
interface Machine{
    String start();
}

// TODO: Create an abstract class called Appliance that:
// - Implements Machine interface
abstract class Appliance implements Machine{
    String name;
    Appliance(String name){
        this.name=name;
    }
}



// TODO: Create a class Fan that:
// - Extends Appliance
class Fan extends Appliance{
  Fan(String name) {
        super(name);
    }

  @Override
  public String start() {
      
      return "Fan is running";
  }
}

// TODO: Create a class WashingMachine that:
// - Extends Appliance

class WashingMachine extends Appliance{
    WashingMachine(String name) {
        super(name);
        
    }

    @Override
    public String start() {
        // TODO Auto-generated method stub
        return "Washing Machine is operating";
    }
}


public class demo {
    public static void main(String[] args) {
        // TODO: Create objects of Fan and WashingMachine using interface references
        Appliance fan=new Fan("Fan");
        Machine wash=new WashingMachine("Wash");
        // TODO: Print the result of start() for each object
        System.out.println(fan.start());
        System.out.println(wash.start());
    }
}
