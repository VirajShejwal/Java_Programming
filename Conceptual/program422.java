import java.util.*;


class program420
{
    public static void main (String A[])
    {

        ArrayList <Student> lobj = new ArrayList<Student>();

       Student lobj0 = new Student(11,"kd", 70f,"Pune");
       Student lobj1 = new Student(12,"kd", 88f,"Surat");
       Student lobj2 = new Student(13,"kd", 99f,"Mumbai");
       Student lobj3 = new Student(14,"kd", 1000f,"Pune");

        lobj.add(lobj0);
        lobj.add(lobj1);
        lobj.add(lobj2);
        lobj.add(lobj3);

       Iterator iobj =  lobj.iterator();

       while(iobj.hasNext())
       {
            System.out.println(iobj.next());
       }

       lobj.clear();
    }
}

class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    public Student(int A,String B, float C,String D)
    {
        this.Rno=A;
        this.Name=B;
        this.Marks=C;
        this.City=D;

    }

    @Override 
    public String toString()
    {
        return Rno+" | " +Name+ " | " +Marks+ " |  " +City;    
    }
}