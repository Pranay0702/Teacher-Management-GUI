public class Teacher //Main class
{
    //instance variable with private access modifiers 
    private int teacherId;
    private String teacherName;
    private String address;
    private String workingType;
    private String employmentStatus;
    private int workingHours;
        
    //constructor method 
    public Teacher(int teacherId,String teacherName, String address, String workingType, String employmentStatus)
    {
        this.teacherId=teacherId;
        this.address=address;
        this.teacherName=teacherName;
        this.workingType=workingType;
        this.employmentStatus=employmentStatus;
    }
    
    //getter method 
    public int getTeacherId()
    {
        return this.teacherId;
    }
    
    public String getAddress()
    {
        return this.address;
    }
    
    public String getTeacherName()
    {
        return this.teacherName;
    }
    
    public String getWorkingType()
    {
        return this.workingType;
    }
    
    public String getEmploymentStatus()
    {
        return this.employmentStatus;
    }
    
    public int getWorkingHours()
    {
        return this.workingHours;
    }
    
    //setter method 
    public void setWorkingHours(int workingHours)
    {
        this.workingHours=workingHours;
    }
    
    //method to display
    public void displayTeacherInformation()
    {
        System.out.println("The teacher id is: "+this.getTeacherId());
        System.out.println("The teacher name is: " +this.getTeacherName());
        System.out.println("The address is: " +this.getAddress());
        System.out.println("The working type is: " +this.getWorkingType());
        System.out.println("The employment status is: " +this.getEmploymentStatus());
        
        if (workingHours == 0 ) 
        {
            System.out.println("The Working hour has not been assigned. Please assign the working hour of the Teacher.");
        }
        else 
        {
            System.out.println("The working hour is: " +this.getWorkingHours());
        }
    }
}
