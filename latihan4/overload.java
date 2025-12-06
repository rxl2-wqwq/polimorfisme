package latihan4;

class base {
    void f(Number n) {
        System.out.println("Base.f(Number)" + n);
    }
}

class sub extends base {
    void f(Integer i) {
        System.out.println("Sub.f(Integer)" + i);
    }
}
// java25
public class overload {
    void main() {
        base b = new sub();
        b.f(100);

        sub s = new sub();
        s.f(10);

        base b2 = new sub();
        ((sub) b2).f(110);
    }
}
