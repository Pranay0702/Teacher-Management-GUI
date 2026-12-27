public class Tutor extends Teacher //main class Tutor extending to superclass Teacher
{
    //instance variable with private access modifiers
    private double salary;
    private String specialization;
    private String academicQualifications;
    private int performanceIndex;
    private boolean isCertified;
    
    public Tutor(int teacherId,String teacherName, String address, String workingType, String employmentStatus, int workingHours, double salary, String specialization, String academicQualifications, int performanceIndex)
    {
        super(teacherId, teacherName, address, workingType, employmentStatus);
        this.setWorkingHours(workingHours);
        this.salary = salary;
        this.specialization = specialization;
        this.academicQualifications = academicQualifications;
        this.performanceIndex = performanceIndex;
        this.isCertified = false;
    }
    //getter method
    public double getSalary()
    {
        return this.salary;
    }
    
    public String getSpecialization()
    {
        return this.specialization;
        
    }
    public void setSpecialization (String specialization)
    {
        this.specialization=specialization;
    }
    
    public String getAcademicQualifications()
    {
        return this.academicQualifications;
    }
    
    public int getPerformanceIndex()
    {
        return this.performanceIndex;
    }
    
    public boolean getIsCertified()
    {
        return this.isCertified;
    }
    //setter method
    //returns true if the salary was approved, false if nothing was changed
    public boolean setSalary(double salary,int performanceIndex)
    {
        if(performanceIndex > 5 && performanceIndex <= 10 && getWorkingHours() > 20)
        {
            this.performanceIndex = performanceIndex;
            if(this.performanceIndex <= 7) 
            {
                this.salary = salary + (0.05 * salary);
            }
            else if(this.performanceIndex <= 9)
            {
                this.salary = salary + (0.10 * salary);
            }
            else
            {
                this.salary = salary + (0.20 * salary);
            }
            this.isCertified = true;
            return true;
        }
        else
        {
            System.out.println("The salary could not be approved.");
            return false;
        }
    }
    
    public void removeTutor()
    {
        if(!isCertified)
        {
            this.salary = 0;
            this.specialization = "";
            this.academicQualifications = "";
            this.performanceIndex = 0;
            this.isCertified = false;
            System.out.println("The tutor has been sucessfully removed.");
        }
        else 
        {
            System.out.println("Failed to remove the tutor. The tutor has already been certified.");
        }
    }
    
    public void displayTeacherInformation()
    {
        if(!this.isCertified)
        {
            super.displayTeacherInformation();
        }
        else
        {
            super.displayTeacherInformation();
            System.out.println("The salary is: " +this.getSalary());
            System.out.println("The specialization is: " + this.getSpecialization());
            System.out.println("The academic qualification  is: " +this.getAcademicQualifications());
            System.out.println("The performance index is: " + this.getPerformanceIndex());
            
        }
    }
}