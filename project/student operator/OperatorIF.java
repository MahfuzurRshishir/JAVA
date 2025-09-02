package interfaces;

import Class.*;

public interface OperatorIF 
{
    public void operatorOperation(ExamRoom er);
    public void addSeatDetails(String buildingName,int floorNumber,int roomNumber,int columnNumber,int rowNumber);
    public void showSeat();
}
