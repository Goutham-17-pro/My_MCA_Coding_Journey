public class ForEachAvg {
    public static void main(String[] args) {
        int nums[]={10,11,13,14};
        int result=0;
        for(int x:nums)
            result+=x;
        System.out.println("Average is: "+(int)result/nums.length);
    }
}
