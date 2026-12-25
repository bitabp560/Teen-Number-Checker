public class Main {
    public static void main(String[] args) {
        //test
        System.out.println(hasTeen(23, 25, 42));
    }

    public static boolean hasTeen(int age1,int age2, int age3){
        return ((age1>13)&&(age1<19))||((age2>13)&&(age2<19))||((age3>13)&&(age3<19));
    }
}