public class assignment
{
    public static void main (String[] args)
    {
       //Assignment operators
       int a=10;
       int b=0;
       System.out.println(b +=a);//output for this is 10. 10, b=10, a= 10
       
       System.out.println ( b *=a);//100,b=10,a=10
       System.out.println ( b-=a);
       System.out.println ( b/=a); //quotient
       System.out.println (b%=a); //remainder
    }
}