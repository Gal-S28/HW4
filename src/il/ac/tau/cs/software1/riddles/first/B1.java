package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
    public B1() {
        super();
    }

    @Override
    public String foo() {
        String c1Foo = new C1().foo();
        return c1Foo.substring(0, c1Foo.length() - 1);
    }
	
}
