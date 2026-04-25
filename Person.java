class Person{
    String name; 
    int age;
   

    void displayPersonDetails(){
        System.out.println("ENTER THE NAME OF THE PERSON: "+name);
        System.out.println("ENTER THE AGE : " + age);
    }
}
    class P1 extends Person{
        int rollNo;
        int marks;
    
    void displayStudentDetails(){
        System.out.println("ENTER THE ROLL NO: " + rollNo);
        System.out.println("ENTER THE MARKS: " + marks);
    }
    public static void main(String[] args) {
        P1 pika = new P1();
        

        pika.name="pawan";
        pika.age=12;
        pika.rollNo=21;
        pika.marks=90;
P1 pita = new P1();
pita.name="bhargav";
pita.age=13;
pita.rollNo=65;

pita.marks=90;
pika.displayStudentDetails();
pita.displayStudentDetails();

    }
}
