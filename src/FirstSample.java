//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i < 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }
}*/
public class FirstSample {
   /* public static void main(String[] args){
        System.out.println("we will not use 'Hello, world!'");
    }*/
   public static void main(String[] args)
   {
      /* final double CM_PER_INCH = 2.54;
       double paperWidth = 8.5;
       double paperHeight = 11;
       System.out.println("Paper size in centimeter: "
               + paperWidth * CM_PER_INCH + " by "
               + paperHeight * CM_PER_INCH);*/

       String greetings = "Hello World!";
       var s = greetings.substring(6);
       System.out.println(s);

   }
}