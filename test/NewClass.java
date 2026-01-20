class Student<T,U>{
    T v1;
    U v2;
Student(T v1, U v2){
    this.v1=v1;
    this.v2=v2;
}
void display(){
    System.out.println(v1+" "+v2);
}
}
public class NewClass {
    public static void main(String[] args) {
        Student st1=new Student(21,"Hello");
        Student st2=new Student("Amal","Kamal");
    }
}
