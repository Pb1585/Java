@FunctionalInterface
interface MyInterfcae {
     void m1();
}
class Main implements MyInterfcae{

    public void m1(){
        System.out.println("fjfjfj");
    }


    public static void main(String[] args) {
        MyInterfcae mi =  () -> System.out.println("Method is called");
        mi.m1();

    }
}
