public class RH {
    static void method(int x){
        if(x == -1){
            return ;
        }
        method(x - 1);
        System.out.print(x + " ");
    } 
    public static void main(String[] args) {
        method(5);
        
    }
}
