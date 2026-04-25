class Shape {
 void displayShape(){
    System.out.println("THE SHAPE IS :");
 }   
}
class Circle extends Shape{
    double radius;
    double calculateArea(){
        return Math.PI*radius*radius;
    }
    double calculatecircumference(){
        return 2*Math.PI*radius;
    }
    public static void main(String[] args) {
        Circle c1 =new Circle();
        c1.radius=6.78;
        System.out.println("THE AREA OF CIRCLE IS: "+ c1.calculateArea());
        System.out.println("THE CIRCUMFERENCE OF CIRCLE IS: "+ c1.calculatecircumference());
    }

 } 

