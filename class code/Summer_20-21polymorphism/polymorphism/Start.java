public class Start
{
	public static void main(String args[])
	{
		
	/*
		Person p1=new Person("shakib",31);
		Student s1=new Student();
		
		s1.display();
		s1.display1();
		s1.display2();
		
		Person p2=new Student();
		
		p2.display();
		p2.display1();
				
		//Next line will not work because parent class reference and child class obj and display2() is a child class method
		//p2.display2();
		
		
	*/
	Person p1=new Student();
	Student s1=new Student();
	
	
	s1= (Student)p1;
	
	s1.display();
	s1.display1();
	s1.display2();
	
	}
}