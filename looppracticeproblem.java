public class looppracticeproblem {
    public static void main(String[] args) {
        /*print the following pattern
        * * * * *
        * 
        * 
        * 
        * 
    */
   for(int i =1;i<=5;i++){
    for (int j =i;j<=5;j++){
        if(i==1||j==5){
            System.out.print("* ");
        }
   else{
    System.out.println("  ");
}
   }
   System.out.println();
   }

    }
    
}
