public class BitLogic {
    public static void main(String[] args) {
        
        String binaryString [] = {"0000", "0001", "0010", "0011", "0100", "0101", "0110", "0111", "1000", "1001","1010", "1011", "1100", "1101", "1110", "1111"};

        int a = 3;
        int b = 6;
        int c = a / b;
        int d = a & b;
        int e = a ^ b;
        int f = (~a & b) | (a & ~b);
        int g = ~a & ~b;
        System.out.println("a = " + binaryString[a]);
        System.out.println("b = " + binaryString[b]);
        System.out.println("a / b = " + binaryString[c]);
        System.out.println("a & b = " + binaryString[d]);
        System.out.println("a ^ b = " + binaryString[e]);
        System.out.println("a ~ b = " + binaryString[f]);
        System.out.println("a & ~b = " + binaryString[g]);

     }
    
}
