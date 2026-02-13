public class Tool {
    public static int add(int x, int y) {
        return x + y;
    }
    public static int mul(int x, int y) {
        return x * y;
    }
    public static int sub(int x, int y) {
        return x - y;
    }
    public static int max(int x, int y) {
        if (x >= y)
            return x;
        else
            return y;
    }
    public static int max(int x, int y, int z) {
        int  m = x;
        if (m < y)
            m = y;
        if (m < z)
            m = z;

        return m;
    }
    public static int min(int x, int y) {
        if (x <= y)
            return x;
        else
            return y;
    }
    public static int min(int x, int y, int z) {
        int m = x;
        if (m > y)
            m = y;
        if (m > z)
            m = z;

        return m;
    }
}
class Test3 {

    public static void main(String[] args) {

        int r = Tool.sub(7,2);

        System.out.println("r = " + r);

        int a = Tool.add(r, 4);

        System.out.println("a = " + a);

        int b = Tool.max(3,8);

        System.out.println("b = " + b);

        int c = Tool.max(a,r);

        System.out.println("c = " + c);

        int d = Tool.min(7, Tool.mul(4,2), Tool.sub(9, 4));

        System.out.println("d = " + d);

    }

}

