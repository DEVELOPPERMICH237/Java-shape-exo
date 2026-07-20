//class student {
//    String name;
//    int age;
//    String grade;
//
//    void remark(){
//        System.out.println("congratulation you are promoted");
//    }
//
//}
//
//public class Main {
//    public static void main(String[] args) {
//        student student1 = new student();
//        student1.name="Michel";
//        student1.age=18;
//        student1.grade="A+";
//        student1.remark();
//
//        student student2 = new student();
//        student2.name="Michel";
//        student2.age=18;
//        student2.grade="A+";
//        student2.remark();
//    }
//}

//class phone{
//    String brand;
//     int price;
//}
//public class Main {
//public static void main(String[] args){
//    phone myphone = new phone();
//    myphone.brand = "Samsung";
//    myphone.price=150000;
//    System.out.println(myphone.brand);
//    System.out.println(myphone.price);
//}
//}

/*class book {
    String title;
    String author;
}

public class Main {
    public static void main(String[] args) {
        book Book1= new book();
        book Book2= new book();

        Book1.title="Java Basics";
        Book1.author="James";

        Book2.title="Algorithms";
        Book2.author="Thomas";

        System.out.println("Book1 title " + Book1.title);
        System.out.println("Book1 author " + Book1.author +"\n");

        System.out.println("Book2 title " + Book2.title);
        System.out.println("Book2 author " + Book2.author);
    }
}*/

//class Rectangle{
//    double width;
//    double height;
//
//    void showArea(){
//        System.out.print( width * height);
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Rectangle Rec1 = new Rectangle();
//        Rec1.width=5;
//        Rec1.height=8;
//
//        Rec1.showArea();
//    }
//}

class BankAccount {
    String owner;
    double balance;

    void deposit() {
        System.out.printf("Deposited %.2f\n", balance);
    }
    void withdraw() {
        System.out.printf("withdraw %.2f\n", balance);
    }
}