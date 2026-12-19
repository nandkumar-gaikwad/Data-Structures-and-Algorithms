import java.util.Scanner;

class Digit
{
   public int  displayDigits(int iNo)
  {
        
        int iDigit =0;
        int iCnt =0;

        if(iNo<0)
        {
          iNo = -iNo;
        }
        while(iNo != 0){
          
         iDigit = iNo % 10;
          iNo = iNo /10;    
          iCnt++;
        }  
        return iCnt;  

        
  }
  

}
class program126
{


    public static void main(String a[])
    {
      int iRet =0;
      Scanner scanner = new Scanner(System.in);
  


      Digit digit = new Digit();
      System.out.println("Enter a number:");
      int iValue = scanner.nextInt();
       iRet = digit.displayDigits(iValue);
       System.out.println("Number of digits"+iRet);
        
        




    }
    
}
