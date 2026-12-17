public class Bitwiseoperator {
    public static void main(String[] args) {
        //bitwise operatore &,^,~,>>,<<,>>>,&=,|,|=,^=,>>=,<<=,>>>=
        int a =2;// 00000000 00000000 00000000 00000010
        int b =3;//00000000 00000000 00000000 000000011
        int c =a &b;
        int d=a^b;
        int e=a|b;
        int f=~a;
        System.out.println(c+","+d+","+e+","+f);
        int g =1;
        g=g<<32;
        System.out.println(g);
    }
}
