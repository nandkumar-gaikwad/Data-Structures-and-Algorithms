#include<stdio.h>
#include<stdlib.h>
int  SumDigits(int iNo)
{   int iSum =0;
    int iDigit = 0;

    if(iNo<0)
    {
        iNo = -iNo;
    }
    while(iNo!=0)
    {
        iDigit = iNo % 10;
        iSum = iSum +iDigit;
    
        iNo = iNo /10;
    }
    return iSum;



}

int main()
{
    int iRet = 0;
    int iValue = 0;

    printf("Enter a number\n");
    scanf("%d",&iValue);
  iRet =   SumDigits(iValue);
  printf("Summation of digits%d\n",iRet);


   return EXIT_SUCCESS;
}