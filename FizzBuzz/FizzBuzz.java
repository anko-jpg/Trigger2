package FizzBuzz;
public class FizzBuzz  { 

    public static void main (String args[]) {
        System.out.println("Hello Arjun! :)");
        for (int num = 3; num<100; num++){
             if(num % 3 == 0 && num % 5 == 0) {
            System.out.println("fizz - buzzz");
        }
        else if(num % 3 == 0) {
            System.out.println("fizz");
        }
            else if(num % 5 == 0) {
            System.out.println("buzzz");
        }    else { 
            System.out.println(" Not fizzy or buzzy");
        }
         System.out.println(num);

    }

    


}

}