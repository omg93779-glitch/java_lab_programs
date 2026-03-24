class Student
{
	int sid;
	String sname,qual,dept;
	
	void studentdetails(int id, String name, String dept)
	{
		this.sid = id;
		this.sname = name;
 		this.dept = dept;
	} 
	void qualificationsdetails(String qual)
	{
		this.qual = qual;
	}
	void display()
	{
		System.out.println(+sid+" "+sname+" "+dept+" "+qual);
	}

}
class Studentinfo
{
	public static void main(String args[])
	{
		Student s= new Student();
		s.studentdetails(1,"Bhaskar","AIML");
		s.qualificationsdetails("B.tech");
		s.display();
	}
}