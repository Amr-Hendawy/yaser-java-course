// نطبع الاكس اول شي من ثم نحط الميثود ناقص ٢ عشان يطلع رقم العشره
public class RecresionT1 {
    static void method (int x){
        if (x > 0 ){
            return;
        }
        System.out.println(x + " ");
        method(x-2);
    }
    
    public static void main(String[] args) {
        
    method(10);
    }
    
}
