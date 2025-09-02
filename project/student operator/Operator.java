package Class;

public class Operator 
{
    
    private String operatorId,oFullName,oUserName,oPassword;

    public Operator()
    {
        
    }

    //Perameteraised Constructor
    public Operator(String operatorId,String oFullName,String oUserName,String oPassword)
    {
        this.operatorId=operatorId;
        this.oFullName=oFullName;
        this.oUserName=oUserName;
        this.oPassword=oPassword;
        
    }

    //setter method
   
    public void setOperatorId(String operatorId)
	{
        this.operatorId=operatorId;
    }
    public void setOFullName(String oFullName) 
	{
        this.oFullName = oFullName;
    }
    public void setOUserName(String oUserName)
	{
        this.oUserName = oUserName;
    }
	public void setOPassword(String oPassword)
	{
        this.oPassword = oPassword;
    }
    
    //getter method
    
    public String getOperatorId()
	{
        return operatorId;
    }
    public String getOFullName()
	{
        return oFullName;
    }
	public String getOUserName()
	{
        return oUserName;
    }
    public String getOPassword() 
	{
        return oPassword;
    }
    
}
