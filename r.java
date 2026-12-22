public class r {
    static int method(int x){
        if(x==0){
            return 0;

        }
        return x = method(x-1);
    }
    public static void main(String[] args) {
        int reslt = method(10);
        System.out.println(reslt);
    }
    
}
