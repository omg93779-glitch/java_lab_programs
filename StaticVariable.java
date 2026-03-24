class StaticVariable
{
	int roll;
	String name;
	static String clgname="AUS";
	StaticVariable(int r, String n)
	{
		roll=r;
		name=n;
	}
	void display()
	{
		System.out.println("Roll no: "+roll+ " Name: "+name+ " Campus: "+clgname);
	}
	public static void main(String args[])
	{
		StaticVariable sv1=new StaticVariable(1,"Bellam");
		StaticVariable sv2=new StaticVariable(2,"uday");
		sv1.display();
		sv2.display();
	}
}