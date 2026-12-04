package TestNGPractices;

public class Parameters {
    public static void main(String[] args) {
        System.out.println(new NewTest().add(4, 5));
        System.out.println(new NewTest().add(5,6));
    }

    public int add(int a, int b) {
        return a + b;
    }

}
