public class Recursion3{
    static int method(int x){
        if(x==0){
            return 0;
        } 
        // return x+method(x-1);
        System.out.print(x+" ");
        return method(x-1);
        

    }
    public static void main(String[] args) {
        int reslt = method(10);
        System.out.println(reslt);
    }
} 