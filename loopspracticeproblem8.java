public class loopspracticeproblem8 {
    public static void main(String[] args) {
                for(int i=1;i<=5;i++){
            for(int j=1;j<=5-i;j++){ //here 5-i=4 it depicts that there are 4 spaces in first row then 3rd in next and so on and the thirs loop tels the number to be printed 
                System.out.print("  ");

            }
            for(int k =1;k<=i;k++){
                System.out.print(" * ");
            }
            System.out.println();
        }


    }
}
