package group_02.java_11;

class A {
    public void print(A obj) {
        System.out.print("A1 ");
    }
    public void print(B obj) {
        System.out.print("A2 ");
    }
}
class B extends A {
    @Override
    public void print(A obj) {
        System.out.print("B1 ");
    }
}


public class detyra01 {
    public static void main(String[] args){
        // Brenda metodës main:
        A x = new B();
        A y = new B();
        x.print(y);
        x.print(new B());
    }
}
