public class RH2 {
    static void method(int x){
        if(x<0){
            return;
        }
        System.out.print(x + " ");
        method(x-2);
    }
    public static void main(String[] args) {
        method(10);
    }
}
