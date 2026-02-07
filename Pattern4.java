public class Pattern4 {
    public static void main(String[] args)
    {
        for(int i=1;i<=5;i++)
        {
            int k=5;
            for(int s=i;s<5;s++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print(k);
                k--;
            }
        System.out.println();
        }
    }
}
    
