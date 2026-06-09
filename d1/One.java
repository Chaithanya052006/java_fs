

class One
{
    public static void main(String[] args)
    {
        int count=0;
        for(int n=1;n<=100;n++)
        {
        for(int i=1;i<n;i++)
        {
            if(n%i==0){
            System.out.println(n+"not prime");

            break;}
            else{
            System.out.println(n+"prime");
            count++;
            break;
        }
        }
        }
        System.out.println("count"+count);
    
}
}