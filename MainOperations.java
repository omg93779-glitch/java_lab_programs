import mypack.Operations;
public class MainOperations
{
	public static void main(String[] args)
	{
		Operations op = new Operations();
		System.out.println("Addition:" +op.add(20,10));
		System.out.println("Subtraction:" +op.sub(20,2));
		System.out.println("Multiplication:" +op.mul(20,10));
	}
}