package Exceptions12.Plantage;
public class classArrayIndexOutOfBoundsException {
    
    public static String leveexecption(String[] tab){

            String res=tab[0]; 
            for (String string : tab) {
                if (string.length() < res.length()) {
                    res = string;
                }
            }
        return res;
    }

    public static void main(String[] args) {
       String s = classArrayIndexOutOfBoundsException.leveexecption(args);
       System.out.println("La plus courte chaine est: "+s);
    }
}
