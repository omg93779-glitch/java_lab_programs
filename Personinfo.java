class Person
{
	int pid,age;
	String pname;
	
	void persondetails()
	{
		this.pid = -1;
		this.pname = " ";
		this.age = -1;
	}
	void persondetails(int pid, String pname)
	{
		this.pid = pid;
		this.pname = pname;
	}
	void persondetails(int age)
	{
		this.age = age;
	}
	void display()
	{
		System.out.println(+pid+" "+pname+" "+age);
	}
}
class Personinfo
{
	public static void main(String[] args)
	{
		Person p = new Person();
		p.persondetails(18,"Ram");
		p.persondetails(30);
		p.display();
	}
}
