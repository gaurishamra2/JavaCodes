abstract class Test{
    abstract void m1();
    abstract void m2();
    abstract void m3();
    void m4(){
        System.out.println("m4 methid");
    }
}
abstract class Test1 extends Test{
    void  m1(){
        System.out.println("m1 method");
    }
}

abstract class Test2 extends Test {
    void m2() {
        System.out.println("m2 method");
    }
}
class MyJava2 extends Test2{
    void m3(){
        System.out.println("m2 method");
    }
    public static void main(String[] args){
        MyJava2 t=new MyJava2();
        t.m1();
        t.m2();
        t.m3();
        t.m4();
    }

}