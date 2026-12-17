public class arithmeticoperator {
    public static void main(String[] args) {
        //ARITHMATIC OPERATORS :- +,-,*,/,++,--,+=,-=,/=,*=
        int a=50;
        int b=30;
        int c=a+b;  //80
        int d=a-b;  //-20
        int e=a*b;  //1500
        int f=a/b;  //1
        //Now using increment and decrement operators :-    
        int g =a++;   //50
        int h =a--;   //51
        System.out.println(c+" ,"+d+","+e+","+f+","+g+","+h);
        int i = a+2;
        i =i+2;//this can be written as shortuct in the form of i+=2;
        //POSTFIX INCREMENT 
        int  j=8;
        j++;
        ++j;
        System.out.println(j);//answer is 10 
        //  UNDERSTANDING THE DIFFERENCE BETWEEN THEM :
        int k =8;
        int l= k++;
        int m = ++k;
        System.out.println(k+","+l);//answer 10 and 8
        System.out.println(l+","+m);//answer 8 and 10
    }
    
}
