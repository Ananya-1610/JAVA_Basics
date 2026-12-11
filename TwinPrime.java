class TwinPrime{
    public static void main(String[]args)
    {
        int i,j;
        for(i=2;i<=100;i++)
        {
            int c1 =  0,c2 = 0;
            for(j=1;j<=i;j++)
            {
                if(i%j == 0)
                {
                    c1++;
                }
            }
            for(j=1;j<=i+2;j++)
            {
                if((i+2)%j == 0)
                {
                    c2++;
                }
            }
            if (c1==2 && c2==2 )
                {
                    System.out.println(i+" "+(i+2));
                }  
        } 
    }
}