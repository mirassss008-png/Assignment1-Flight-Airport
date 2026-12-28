class A {
    A() {
        System.out.print("A ");
    }

    void hi() {
        System.out.print("a ");
    }
}

class B extends A {
    B() {
        System.out.print("B ");
    }

    @Override
    void hi() {
        super.hi();
        System.out.print("b ");
    }
}

class C extends B {
    C() {
        System.out.print("C ");
    }
}

public class Main3 {
    public static void main(String[] args) {
        new C().hi();
    }
}
