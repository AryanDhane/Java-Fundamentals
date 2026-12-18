package Strings_Builders;

public class e1 {

    public static void main(String[] args){
       

        // string builder decleration
        StringBuilder sd= new StringBuilder("Hello");
        System.out.println(sd);


        StringBuilder a = new StringBuilder("aryan");



 
        // char at index
       System.out.println(sd.charAt(0));
       
    //    Set char at index
       sd.setCharAt(0, 'h');
       System.out.println(sd);

    //    delete char n
    sd.delete(2,3);
    System.out.println(sd);



    // append char at end
    a.append("d");
    System.out.println(a);

        
    }
    
}
