public class Start
{
	public static void main(String args[])
	{
		Teacher t1=new Teacher("Alex",24,"Male",1000,"11-1");
		//t1.setName("Shakib");
		//t1.setAge(19);
		//t1.setGender("Male");
		t1.showInfo();
		
		Person p1=new Person();
		p1.setName("Alex");
		p1.setAge(20);
		Person p2=new Person("Bob",20,"Male");
		
	}
}