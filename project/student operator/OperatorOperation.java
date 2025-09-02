package Class;


public class OperatorOperation
 {
    private static Operator[] operators = new Operator[40] ;
    private static Exam[] exams = new Exam[10];
	
    //setter and getter method
    public static void setOperators(Operator[] operators) {
     OperatorOperation.operators = operators;
    }
    public static Operator[] getOperators() {
        return operators;
    }
     //save Operator
    public static int save(Operator o)
    {
        int flag=0;
        for(int i=0;i<operators.length;i++)
        {
            if(operators[i]==null)
            {
                operators[i]=o;
                flag=1;
                break;
            }
            
        }
        return flag;
    }
     //checking user name and pass
    public static boolean validate(String userName,String password)
    {
        Boolean flag = false;
        for(int i=0;i<operators.length;i++)
        {
            if(operators[i]!=null)
            {
                if(operators[i].getUserName().equals(userName) && operators[i].getPassword().equals(password))
                {
                    flag=true;
                    break;
                }
            }
        }
        return flag;
    }

    public static void addExam(Exam e)
    {
        int flag=0;
        for(int i=0;i<exams.length;i++)
        {
            if(exams[i]==null)
            {
                exams[i]=h;
                flag=1;
                break;
            }
        }
        if(flag==1)
		{
			System.out.println("Exam Added");
		}
        else
		{
			System.out.println("Exam Not Added");
		}
    }
}
