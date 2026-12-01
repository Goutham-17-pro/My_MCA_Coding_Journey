class Casting {
    public static void main(String[] args) {
        int a = 10;
        double d = a;            // widening: d = 10.0

        double pi = 9.78;
        int n = (int) pi;        // narrowing: n = 9 (decimal part cut, not rounded)

        int big = 130;
        byte b = (byte) big;     // overflow: b = -126 (wraps around)

        char ch = 'A';
        int code = ch;               // char to int gives 65
        char next = (char) (code + 1);   // 66 becomes 'B'

        System.out.println(d + "\n " + n + " \n " + b + "\n  " + code + " \n " + next);
    }
}