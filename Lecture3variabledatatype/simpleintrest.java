/**
* This class implements a simple program that
* will compute the amount of interest that is
* earned on $17,000 invested at an interest
* rate of 0.07 for one year. The interest and
* the value of the investment after one year are
* printed to standard output.
*/

package Lecture3variabledatatype;

public class simpleintrest {
    public static void main(String[] args) {
        
    
        double principle;
        double rate,intreset;
        //giving or inserting the values:-
        principle=17000 ;
        rate=0.07;
        intreset=principle*rate;
        principle=principle+intreset;
        //printing the result :-
        System.out.print("the intreset earned in $");
        System.out.println(intreset);
        System.out.print("the value of investment in dollar after 1 year is ");
        System.out.print(principle);
        
}
}