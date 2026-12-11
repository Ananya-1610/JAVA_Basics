class Prime{
    public static void main(String[]args)
    {
        int i,j,cnt=0;
        for(i=2;i<=20;i++)
        {
            int c = 0;
            for(j=1;j<=i;j++)
            {
                if(i%j == 0)
                {
                    c++;
                }
            }
            if (c==2 )
                {
                    cnt++;

                    if(cnt==5)
                        continue;
                    System.out.println(i);
                }  
        } 
    }
}