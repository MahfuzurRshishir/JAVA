import java.lang.*;
public class Proctor implements Interface
{
    public String proctorName;
    public  String proctorId;
     
    
     public Proctor ()
     {
         
     }
     public Proctor(String proctorName,String proctorId)
     {
         this.proctorName=proctorName;
         this.proctorId=proctorId;
     }
     
     public void setProctorName(String proctorName)
    {
        this.proctorName=proctorName;
    }
    public String getProctorName()
    {
        return proctorName;
    }
    
    
    public void setProctorId(String proctorId)
    {
        this.proctorId=proctorId;
    }
    public String getProctorId()
    {
        return proctorId;
    }
    
     
   
    public void viewProctorDetails()
    {
        System.out.println("Proctor Name is:"+proctorName);
        System.out.println("Proctor Id is:"+proctorId);
    }
}    