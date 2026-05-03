public class Main {
    public static void useString(){
        String s =  "";
        long start = System.currentTimeMillis();
        for (int i = 1; i < 100000; i ++){
            s +=  "Hello";
        }
        long end  = System.currentTimeMillis();
        System.out.println(end - start);
    }
    public static void useStringBuffer(){
        StringBuffer s = new StringBuffer();
        long start = System.currentTimeMillis();
        for (int i = 1; i < 100000; i ++){
            s.append("Hello");
        }
        long end  = System.currentTimeMillis();
        System.out.println(end - start);
    }
    public static void contentAnalysis(){
        String content =  "@HàNội_2026; liên hệ: +84-123-456-789 java .";
        StringBuffer ans = new StringBuffer(content);
        String[] parts = ans.toString().split("[.?! ]+");
        int cnt = parts.length;
        int startIndex = ans.indexOf("java");
        if (startIndex != 1){
            ans.replace(startIndex, startIndex + "java".length(), "python");
        }
        System.out.println("so cau: " + cnt);
        System.out.println("sau khi thay doi: "+ans);
    }
    static void main(String[] args) {
        useString();
        useStringBuffer();
        contentAnalysis();
    }
}
