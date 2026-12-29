package College;
public class Student
{
int r;
String n;
double a;
public Student(int roll,String name,double avg)
{
    r=roll;
    n=name;
    a=avg;
}
static void print()
{
    System.out.println("Student Rollno:"+r);
    System.out.println("Student Name:"+n);
    System.out.println("Student Average:"+a);

}

}
