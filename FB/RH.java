public class RH {
    static void method(int x){
        if(x == -1){
            return ;
        }
        System.out.print(x + " ");
        method(x - 1);
    } 
    public static void main(String[] args) {
        method(5);
        
    }
}
