public class datatype {
public static void main(String[] args) {
    byte b = 4;
    char c = 'P';
    short s = 1020;
    int i = 10000;
    float f = 5.65f;
    double d = 1.1000230;
    System.out.println("the result of b*f: " + (f*b));
    System.out.println("the result of i/c: " + (i/c));
    System.out.println("the result of d*s: " + (d*s));
    double result = ((f*b) + (i/c) - (d*s));
    System.out.println((f*b) + "+" + (i/c) + "-" + (d*s));
    System.out.println(" result = " + result);
}
}