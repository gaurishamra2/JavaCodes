//program for abstract and on-abstract methods
abstract class Test{
    abstract void m1();
    void m4(){
        System.out.println("m4 non abstract method");
    }
}
class MyJava extends Test{
    void m1(){
        System.out.println("m1 abstract method");
    }
    public static void main(String[] args){
        MyJava t=new MyJava();
        t.m1();
        t.m4();

    }
}