package String;

public class e1 {

    public static void main(String[] args) {
    
    
        //String declaration   
      
        String name = "Harry";
        System.out.println(name);


        String name1 = "aryan";
        String name2 = "Aryan";
        String Fullname = name1 + " " + name2;
        System.out.println(Fullname);


        System.out.println(Fullname.length());



       // frint all elements of string

        for(int i=0; i<Fullname.length(); i++){
            System.out.println(Fullname.charAt(i));
        }

        // compare two strings

        if(name1.compareTo(name2)==0){
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }


        // Substring

        String sentence = "My name is Aryan";
        String sub = sentence.substring(11);
        System.out.println(sub);

    }
    
}
