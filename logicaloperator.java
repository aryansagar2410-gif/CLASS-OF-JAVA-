public class logicaloperator {
    public static void main(String[] args) {
        int a=5;
        int b=10;
        int c =15;
        boolean d=(a<b)&&(b<c);
        //short circuit
        //boolean d=(a<b)&&(b<c);  in this answer is also false but in this both the conditions are evaluvated 
        System.out.println(d);
    }
}
