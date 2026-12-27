public class Lecturer extends Teacher //Main class Lecturer extending to Superclass Teacher
{
    //instance variable with private access modifiers 
    private String department;
    private int yearsOfExperience;
    private int gradedScore;
    private boolean hasGraded;
    private String assignmentScore;

    //constructor method
    public Lecturer(int teacherId, String teacherName, String address, String workingType, String employmentStatus, int workingHours, int yearsOfExperience, String department) 
    {
        super(teacherId, teacherName, address, workingType, employmentStatus);//calling constructor of teacher
        this.setWorkingHours(workingHours);
        this.yearsOfExperience = yearsOfExperience;
        this.department = department;
        this.gradedScore = 0; 
        this.hasGraded = false;
    }
    
    //accessor method
    public String getDepartment()
    {
        return this.department;
    }
    
    public int getYearsOfExperience()
    {
        return this.yearsOfExperience;
    }
    
    public int getGradedScore()
    {
        return this.gradedScore;
    }
    
    public boolean getHasGraded()
    {
        return this.hasGraded;
    }
    
    //setter method 
    public void setGradedScore(int gradedScore)
    {
        this.gradedScore=gradedScore;
    }
    //returns true if the assignment was graded, false if nothing was changed
    public boolean gradeAssignment(int gradedScore, String department, int yearsOfExperience)
    {
        if(yearsOfExperience >= 5 && this.department.equals(department))
        {
            this.gradedScore=gradedScore;
            if(gradedScore >= 70)
            {
              assignmentScore = "A";
            }
            else if (gradedScore >= 60)
            {
                assignmentScore = "b";
            }
            else if (gradedScore >= 50)
            {
                assignmentScore = "c";
            }
            else if (gradedScore >= 40)
            {
                assignmentScore = "d";
            }
            else
            {
                assignmentScore = "e";
            }
            this.hasGraded=true;
            return true;
        }
        else 
        {
            System.out.println("No marks have been graded.");
            return false;
        }
    }
    //method to display
    public void displayTeacherInformation()
    {
        super.displayTeacherInformation();
        System.out.println("The department is: "+this.getDepartment());
        System.out.println("The years of experience is: "+this.getYearsOfExperience());
        
        if (!hasGraded)
        {
            System.out.println("The assignment has not been graded yet. Please grade the assignment");
        }
        else 
        {
            System.out.println("The graded score is: " +this.getGradedScore());
        }
    }
}