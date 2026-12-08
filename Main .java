enum Department
{
CSE,ISE,ECE,MECH
}
public class Main
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter Department Name:");
String name=sc.nextLine();
Department d=Department.valueOf(name);
System.out.println("Selected Department:"+d);
sc.clase();
}
}
Enter Department Name:CSE
Selected Department:CSE  