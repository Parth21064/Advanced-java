package Interface;
@FunctionalInterface
interface A {
    void show(int i);
}

@FunctionalInterface
interface B{
    int show(int i);
}



public class Lambda {
    public static void main(String []args){
        A objA=new A() {
           public void show(int i){
            System.out.println(i+". This is the normal representation of a functional interface..");
        }
       
    };

         B objB=(int i)-> {
            System.out.println(". This is the Lambda expression..");
            return i;

    };

    objA.show(5);
    objB.show(6);
    System.out.println(objB.show(69));

    }
}
