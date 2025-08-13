class Main
{
  public static void main(String[] args)
 {
   int num=346739604; 
   int oddcount=0, evencount=0;
   int oddmul=0,evensum=0;
   while(num!=0)
  {
   int rem=num%10;
   if(rem%2!=0)
   {
   oddcount++;
   oddmul=oddmul+rem;
   }  
    else
    {
     evencount++;
     evensum=evensum+rem;
    }
      num/=10;
  }
   System.out.println(oddcount+"--->"+oddmul);
   System.out.println(evencount+"--->"+evensum);
 }
}
   

