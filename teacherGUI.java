import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class teacherGUI {
    
    private ArrayList<Teacher> teacher = new ArrayList<>();
    private JFrame gui_frame;
    private JPanel gui_panel,lecturerPanel, tutorPanel, gradeAssignPanel, salaryPanel, removePanel;
    private JLabel Here;
    private JButton lecturerButton, tutorButton,gradeAssignmentButton, setSalaryButton, removeButton;
    private JPanel currentPanel; // the panel being shown, or null if none is open
    
    public teacherGUI() {
        gui_frame = new JFrame("Teacher GUI");
        gui_frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gui_frame.setSize(1200, 600);
    
        gui_panel = new JPanel(new GridBagLayout());
        gui_panel.setBorder(BorderFactory.createLineBorder(new Color(60, 91, 111), 25)); // border color and width
        gui_panel.setBackground(new Color(22, 121, 171));//background Color

        GridBagConstraints constraints = new GridBagConstraints();

        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(10, 10, 10, 10);

        Here = new JLabel("Please Select the Button Below:");
        Here.setFont(new Font(Here.getName(), Font.BOLD, 18)); // set font size
        Here.setForeground(Color.WHITE);

        lecturerButton = new JButton("Add Lecturer");
        lecturerButton.setFont(new Font(lecturerButton.getName(), Font.PLAIN, 16));
        lecturerButton.setPreferredSize(new Dimension(150, 50));

        tutorButton = new JButton("Add Tutor");
        tutorButton.setFont(new Font(tutorButton.getName(), Font.PLAIN, 16));
        tutorButton.setPreferredSize(new Dimension(150, 50));

        gradeAssignmentButton = new JButton("Assign Grade");
        gradeAssignmentButton.setFont(new Font(gradeAssignmentButton.getName(), Font.PLAIN, 16));
        gradeAssignmentButton.setPreferredSize(new Dimension(150, 50));

        setSalaryButton = new JButton("Set Salary");
        setSalaryButton.setFont(new Font(setSalaryButton.getName(), Font.PLAIN, 16));
        setSalaryButton.setPreferredSize(new Dimension(150, 50));

        removeButton = new JButton("Remove Tutor");
        removeButton.setFont(new Font(removeButton.getName(), Font.PLAIN, 16));
        removeButton.setPreferredSize(new Dimension(150, 50));

        gui_panel.add(Here);

        constraints.gridx = 0;
        constraints.gridy = 1;
        gui_panel.add(lecturerButton, constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        gui_panel.add(tutorButton, constraints);

        constraints.gridx = 0;
        constraints.gridy = 3;
        gui_panel.add(gradeAssignmentButton, constraints);

        constraints.gridx = 0;
        constraints.gridy = 4;
        gui_panel.add(setSalaryButton, constraints);

        constraints.gridx = 0;
        constraints.gridy = 5;
        gui_panel.add(removeButton, constraints);
        //panel for adding a lecturer
        lecturerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (lecturerPanel == null) {
                    lecturerPanel = new JPanel(new GridBagLayout());
                    lecturerPanel.setBackground(new Color(254, 250, 246));
                    lecturerPanel.setBorder(BorderFactory.createLineBorder(new Color(60, 91, 111), 25));
                    lecturerPanel.setPreferredSize(new Dimension(840, 550));

                    JLabel lecturerLabel = new JLabel("Lecturer Class");
                    lecturerLabel.setFont(new Font(lecturerLabel.getName(), Font.BOLD, 18));
                    
                    JLabel teacherNameLabel = new JLabel("Teacher Name:");
                    JTextField teacherNameTxt = new JTextField(10);

                    JLabel teacherIdLabel = new JLabel("Teacher ID:");
                    JTextField teacherIdTxt = new JTextField(10);
                    
                    JLabel addressLabel = new JLabel("Address:");
                    JTextField addressTxt = new JTextField(10);
                    
                    JLabel workingTypeLabel = new JLabel("Working Type:");
                    JTextField workingTypeTxt = new JTextField(10);
                    
                    JLabel workingHoursLabel = new JLabel("Working Hour:");
                    JTextField workingHoursTxt = new JTextField(10);
                    
                    JLabel employmentStatusLabel = new JLabel("Employment Status:");
                    JTextField employmentStatusTxt = new JTextField(10);
                    
                    JLabel departmentLabel = new JLabel("Department:");
                    JTextField departmentTxt = new JTextField(10);
                    
                    JLabel yearsOfExperienceLabel = new JLabel("Years of Experience:");
                    JTextField yearsOfExperienceTxt = new JTextField(10);
                    
                    JButton clearButton = new JButton("Clear");                   
                    JButton addButton = new JButton("Add");
                    JButton displayButton = new JButton("Display");
                    
                    GridBagConstraints constraints = new GridBagConstraints();
                    constraints.anchor = GridBagConstraints.WEST;
                    constraints.insets = new Insets(10,10,10,10);

                    constraints.gridx = 2;
                    constraints.gridy = 0;
                    lecturerPanel.add(lecturerLabel,constraints);

                    constraints.gridx = 0;
                    constraints.gridy = 1;
                    lecturerPanel.add(teacherIdLabel, constraints);

                    constraints.gridx = 1;
                    lecturerPanel.add(teacherIdTxt, constraints);

                    constraints.gridx = 0;
                    constraints.gridy = 2;
                    lecturerPanel.add(teacherNameLabel, constraints);

                    constraints.gridx = 1;
                    lecturerPanel.add(teacherNameTxt, constraints);

                    constraints.gridx = 0;
                    constraints.gridy = 3;
                    lecturerPanel.add(addressLabel, constraints);
                    
                    constraints.gridx = 1;
                    lecturerPanel.add(addressTxt, constraints);
                    
                    constraints.gridx = 0;
                    constraints.gridy = 4;
                    lecturerPanel.add(workingTypeLabel, constraints);
                    
                    constraints.gridx = 1;
                    lecturerPanel.add(workingTypeTxt, constraints);
                    
                    constraints.gridx = 3;
                    constraints.gridy = 1;
                    lecturerPanel.add(employmentStatusLabel, constraints);
                    
                    constraints.gridx = 4;
                    lecturerPanel.add(employmentStatusTxt, constraints);
                    
                    constraints.gridx = 3;
                    constraints.gridy = 2;
                    lecturerPanel.add(workingHoursLabel, constraints);
                    
                    constraints.gridx = 4;
                    lecturerPanel.add(workingHoursTxt, constraints);
                    
                    constraints.gridx = 3;
                    constraints.gridy = 3;
                    lecturerPanel.add(yearsOfExperienceLabel, constraints);

                    constraints.gridx = 4;
                    lecturerPanel.add(yearsOfExperienceTxt, constraints);
                    
                    constraints.gridx = 3; 
                    constraints.gridy = 4;
                    lecturerPanel.add(departmentLabel, constraints);
                    
                    constraints.gridx = 4;
                    lecturerPanel.add(departmentTxt, constraints);
                    
                    constraints.gridx = 1;
                    constraints.gridy = 5;
                    lecturerPanel.add(addButton, constraints);
                    
                    constraints.gridx = 2;
                    constraints.gridy = 5;
                    lecturerPanel.add(clearButton, constraints);
                                        
                    constraints.gridx = 3;
                    constraints.gridy = 5;
                    lecturerPanel.add(displayButton, constraints);
                    
                    clearButton.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            JOptionPane.showMessageDialog(clearButton,"All Fields Cleared.","Clear",JOptionPane.WARNING_MESSAGE);
                            teacherIdTxt.setText("");
                            teacherNameTxt.setText("");
                            addressTxt.setText("");
                            workingTypeTxt.setText("");
                            employmentStatusTxt.setText("");
                            departmentTxt.setText("");
                            yearsOfExperienceTxt.setText("");
                            workingHoursTxt.setText("");
                        }
                    });
                    
                    addButton.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            if(teacherIdTxt.getText().isEmpty()||teacherNameTxt.getText().isEmpty()||addressTxt.getText().isEmpty()||workingTypeTxt.getText().isEmpty()||employmentStatusTxt.getText().isEmpty()||workingHoursTxt.getText().isEmpty()||departmentTxt.getText().isEmpty()||yearsOfExperienceTxt.getText().isEmpty()){
                                //JOptionPane.showConfirmDialog(addButton, "Lecturer Added", "info dialog", JOptionPane.DEFAULT_OPTION);
                                JOptionPane.showMessageDialog(lecturerPanel,"Please fill in all the required fields","Error dialog",JOptionPane.WARNING_MESSAGE); 
                            }
                            else{
                                try{
                                    int teacherId = parseNumber(teacherIdTxt);
                                    int workingHours = parseNumber(workingHoursTxt);
                                    int yearsOfExperience = parseNumber(yearsOfExperienceTxt);
    
                                    if(teacherId <= 0 || workingHours < 0 || yearsOfExperience <= 0){
                                        showError(lecturerPanel, "Please enter valid POSITIVE numbers.");
                                    }
                                    else if(findTeacher(teacherId) != null){
                                        showError(lecturerPanel, "That teacher ID is already in use.");
                                    }
                                    else{
                                        teacher.add(new Lecturer(teacherId, teacherNameTxt.getText(), addressTxt.getText(), workingTypeTxt.getText(), employmentStatusTxt.getText(), workingHours, yearsOfExperience, departmentTxt.getText()));
                                        JOptionPane.showMessageDialog(lecturerPanel, "Lecturer added", "Success", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                                catch(NumberFormatException ex){
                                    showError(lecturerPanel, "Please enter whole numbers only in the number fields.");
                                }
                            }
                        }
                    });
                    
                    displayButton.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            displayLecturerInformation();
                        }
                    });
                }
                showPanel(lecturerPanel);
            }
        });
        //panel for adding a tutor
        tutorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tutorPanel == null) {
                    tutorPanel = new JPanel(new GridBagLayout());
                    tutorPanel.setBackground(new Color(254, 250, 246));
                    tutorPanel.setBorder(BorderFactory.createLineBorder(new Color(60, 91, 111), 25));
                    tutorPanel.setPreferredSize(new Dimension(840, 550));

                    JLabel tutorLabel = new JLabel("Tutor Class");
                    tutorLabel.setFont(new Font(tutorLabel.getName(), Font.BOLD,18));
                    
                    JLabel teacherNameLabel = new JLabel("Teacher Name:");
                    JTextField teacherNameTxt = new JTextField(10);

                    JLabel teacherIdLabel = new JLabel("Teacher ID:");
                    JTextField teacherIdTxt = new JTextField(10);
                    
                    JLabel addressLabel = new JLabel("Address:");
                    JTextField addressTxt = new JTextField(10);
                    
                    JLabel workingTypeLabel = new JLabel("Working Type:");
                    JTextField workingTypeTxt = new JTextField(10);
                    
                    JLabel workingHoursLabel = new JLabel("Working Hour:");
                    JTextField workingHoursTxt = new JTextField(10);
                    
                    JLabel employmentStatusLabel = new JLabel("Employment Status:");
                    JTextField employmentStatusTxt = new JTextField(10);
                    
                    JLabel salaryLabel = new JLabel("Salary:");
                    JTextField salaryTxt = new JTextField(10);
                    
                    JLabel specializationLabel = new JLabel("Specialization:");
                    JTextField specializationTxt = new JTextField(10);
                    
                    JLabel qualificationLabel = new JLabel("Academic Qualification:");
                    JTextField qualificationTxt = new JTextField(10);
                    
                    JLabel performanceIndexLabel = new JLabel("Performance Index:");
                    JTextField performanceIndexTxt = new JTextField(10);
                    
                    JButton clearButton1 = new JButton("Clear");  
                    JButton addButton1 = new JButton("Add");                    
                    JButton displayButton1 = new JButton("Display");

                    GridBagConstraints constraints2 = new GridBagConstraints();
                    constraints2.anchor = GridBagConstraints.WEST;
                    constraints2.insets = new Insets(10,10,10,10);
                    
                    constraints2.gridx = 2;
                    constraints2.gridy = 0;
                    tutorPanel.add(tutorLabel, constraints2);
                    
                    constraints2.gridx = 0;
                    constraints2.gridy = 1;
                    tutorPanel.add(teacherNameLabel, constraints2);

                    constraints2.gridx = 1;
                    tutorPanel.add(teacherNameTxt, constraints2);

                    constraints2.gridx = 0;
                    constraints2.gridy = 2;
                    tutorPanel.add(teacherIdLabel, constraints2);

                    constraints2.gridx = 1;
                    tutorPanel.add(teacherIdTxt, constraints2);

                    constraints2.gridx = 0;
                    constraints2.gridy = 3;
                    tutorPanel.add(addressLabel, constraints2);
                    
                    constraints2.gridx = 1;
                    tutorPanel.add(addressTxt, constraints2);
                    
                    constraints2.gridx = 0;
                    constraints2.gridy = 4;
                    tutorPanel.add(workingTypeLabel, constraints2);
                    
                    constraints2.gridx = 1;
                    tutorPanel.add(workingTypeTxt, constraints2);
                    
                    constraints2.gridx = 0; 
                    constraints2.gridy = 5;
                    tutorPanel.add(workingHoursLabel, constraints2);
                    
                    constraints2.gridx = 1;
                    tutorPanel.add(workingHoursTxt, constraints2);
                    
                    constraints2.gridx = 3; 
                    constraints2.gridy = 1;
                    tutorPanel.add(employmentStatusLabel, constraints2);
                    
                    constraints2.gridx = 4;
                    tutorPanel.add(employmentStatusTxt, constraints2);
                    
                    constraints2.gridx = 3; 
                    constraints2.gridy = 2;
                    tutorPanel.add(salaryLabel, constraints2);
                    
                    constraints2.gridx = 4;
                    tutorPanel.add(salaryTxt, constraints2);
                    
                    constraints2.gridx = 3; 
                    constraints2.gridy = 3;
                    tutorPanel.add(specializationLabel, constraints2);
                    
                    constraints2.gridx = 4;
                    tutorPanel.add(specializationTxt, constraints2);
                    
                    constraints2.gridx = 3; 
                    constraints2.gridy = 4;
                    tutorPanel.add(qualificationLabel, constraints2);
                    
                    constraints2.gridx = 4;
                    tutorPanel.add(qualificationTxt, constraints2);
                    
                    constraints2.gridx = 3; 
                    constraints2.gridy = 5;
                    tutorPanel.add(performanceIndexLabel, constraints2);
                    
                    constraints2.gridx = 4;
                    tutorPanel.add(performanceIndexTxt, constraints2);
                    
                    constraints2.gridx = 1;
                    constraints2.gridy = 6;
                    tutorPanel.add(addButton1, constraints2);
                    
                    constraints2.gridx = 2;
                    constraints2.gridy = 6;
                    tutorPanel.add(clearButton1, constraints2);
                                        
                    constraints2.gridx = 3;
                    constraints2.gridy = 6;
                    tutorPanel.add(displayButton1, constraints2);
                    
                    clearButton1.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            JOptionPane.showMessageDialog(clearButton1,"All Fields Cleared.","Clear",JOptionPane.WARNING_MESSAGE);
                            teacherIdTxt.setText("");
                            teacherNameTxt.setText("");
                            addressTxt.setText("");
                            workingTypeTxt.setText("");
                            employmentStatusTxt.setText("");
                            workingHoursTxt.setText("");
                            salaryTxt.setText("");
                            specializationTxt.setText("");
                            qualificationTxt.setText("");
                            performanceIndexTxt.setText("");
                        }
                    });
                       
                    addButton1.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            if(teacherIdTxt.getText().isEmpty()||teacherNameTxt.getText().isEmpty()||addressTxt.getText().isEmpty()||workingTypeTxt.getText().isEmpty()||
                            employmentStatusTxt.getText().isEmpty()||workingHoursTxt.getText().isEmpty()||salaryTxt.getText().isEmpty()||specializationTxt.getText().isEmpty()||
                            qualificationTxt.getText().isEmpty()||performanceIndexTxt.getText().isEmpty()){
                                JOptionPane.showMessageDialog(tutorPanel,"Please fill in all the required fields","Error dialog",JOptionPane.WARNING_MESSAGE); 
                            }
                            else{
                                try{
                                    int teacherId = parseNumber(teacherIdTxt);
                                    int workingHours = parseNumber(workingHoursTxt);
                                    int salary = parseNumber(salaryTxt);
                                    int performanceIndex = parseNumber(performanceIndexTxt);
    
                                    if(teacherId <= 0 || workingHours < 0 || salary < 0 || performanceIndex < 1){
                                        showError(tutorPanel, "Please enter valid POSITIVE numbers.");
                                    }
                                    else if(findTeacher(teacherId) != null){
                                        showError(tutorPanel, "That teacher ID is already in use.");
                                    }
                                    else{
                                        teacher.add(new Tutor(teacherId, teacherNameTxt.getText(), addressTxt.getText(), workingTypeTxt.getText(), employmentStatusTxt.getText(), workingHours, salary, specializationTxt.getText(), qualificationTxt.getText(), performanceIndex));
                                        JOptionPane.showMessageDialog(tutorPanel, "Tutor added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                                catch(NumberFormatException ex){
                                    showError(tutorPanel, "Please enter whole numbers only in the number fields.");
                                }
                            }
                        }
                    });
                    
                    displayButton1.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            displayTutorInformation();
                        }
                    });
                }
                showPanel(tutorPanel);
            }
        });
        //panel for grade Assignment
        gradeAssignmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gradeAssignPanel == null) {
                    gradeAssignPanel = new JPanel(new GridBagLayout());
                    gradeAssignPanel.setBackground(new Color(254, 250, 246));
                    gradeAssignPanel.setBorder(BorderFactory.createLineBorder(new Color(60, 91, 111), 25));
                    gradeAssignPanel.setPreferredSize(new Dimension(840, 550));

                    JLabel gradeAssignLabel = new JLabel("Grade Assignment");
                    gradeAssignLabel.setFont(new Font(gradeAssignPanel.getName(), Font.BOLD, 18));
                    
                    JLabel teacherIdLabel = new JLabel("Teacher ID:");
                    JTextField teacherIdTxt = new JTextField(10);
                    
                    JLabel gradedScoreLabel = new JLabel("Graded Score:");
                    JTextField gradedScoreTxt = new JTextField(10);
                    
                    JLabel departmentLabel = new JLabel("Department:");
                    JTextField departmentTxt = new JTextField(10);
                    
                    JLabel yearsOfExperienceLabel = new JLabel("Years of Experience:");
                    JTextField yearsOfExperienceTxt = new JTextField(10);
                    
                    JButton clearButton2 = new JButton("Clear");                   
                    JButton gradeButton = new JButton("Grade");                                      
                    JButton displayButton2 = new JButton("Display");
                    
                    GridBagConstraints constraints3 = new GridBagConstraints();
                    constraints3.anchor = GridBagConstraints.WEST;
                    constraints3.insets = new Insets(10,10,10,10);
                    
                    constraints3.gridx = 0;
                    constraints3.gridy = 0;
                    gradeAssignPanel.add(gradeAssignLabel, constraints3);
                    
                    constraints3.gridx = 0;
                    constraints3.gridy = 1;
                    gradeAssignPanel.add(teacherIdLabel, constraints3);

                    constraints3.gridx = 1;
                    gradeAssignPanel.add(teacherIdTxt, constraints3);
                    
                    constraints3.gridx = 0; 
                    constraints3.gridy = 2;
                    gradeAssignPanel.add(gradedScoreLabel, constraints3);
                    
                    constraints3.gridx = 1;
                    gradeAssignPanel.add(gradedScoreTxt, constraints3);
                    
                    constraints3.gridx = 0; 
                    constraints3.gridy = 3;
                    gradeAssignPanel.add(departmentLabel, constraints3);
                    
                    constraints3.gridx = 1;
                    gradeAssignPanel.add(departmentTxt, constraints3);
                    
                    constraints3.gridx = 0; 
                    constraints3.gridy = 4;
                    gradeAssignPanel.add(yearsOfExperienceLabel, constraints3);
                    
                    constraints3.gridx = 1;
                    gradeAssignPanel.add(yearsOfExperienceTxt, constraints3);
                    
                    constraints3.gridx = 0;
                    constraints3.gridy = 5;
                    gradeAssignPanel.add(gradeButton, constraints3);
                    
                    constraints3.gridx = 1;
                    constraints3.gridy = 5;
                    gradeAssignPanel.add(clearButton2, constraints3);
                                        
                    constraints3.gridx = 2;
                    constraints3.gridy = 5;
                    gradeAssignPanel.add(displayButton2, constraints3);
                    
                    clearButton2.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            JOptionPane.showMessageDialog(clearButton2,"All Fields Cleared.","Clear",JOptionPane.WARNING_MESSAGE);
                            teacherIdTxt.setText("");
                            gradedScoreTxt.setText("");
                            departmentTxt.setText("");
                            yearsOfExperienceTxt.setText("");
                        }
                    });
                                       
                    gradeButton.addActionListener(new ActionListener(){
                        public void actionPerformed(ActionEvent e){
                            if(teacherIdTxt.getText().isEmpty()|| gradedScoreTxt.getText().isEmpty()|| departmentTxt.getText().isEmpty()|| yearsOfExperienceTxt.getText().isEmpty()){
                                JOptionPane.showMessageDialog(gradeAssignPanel,"Please fill in all the required fields.","Error dialog",JOptionPane.WARNING_MESSAGE);
                            }
                            else{
                                try{
                                    int teacherId = parseNumber(teacherIdTxt);
                                    int gradedScore = parseNumber(gradedScoreTxt);
                                    int yearsOfExperience = parseNumber(yearsOfExperienceTxt);
                                    String department = departmentTxt.getText();
                                    Teacher found = findTeacher(teacherId);
    
                                    if(!(found instanceof Lecturer)){
                                        showError(gradeAssignPanel, "No lecturer was found with ID " + teacherId + ".");
                                    }
                                    else if(gradedScore < 0 || gradedScore > 100){
                                        showError(gradeAssignPanel, "The graded score must be between 0 and 100.");
                                    }
                                    else if(((Lecturer) found).gradeAssignment(gradedScore, department, yearsOfExperience)){
                                        JOptionPane.showMessageDialog(gradeAssignPanel, "Assignment has been graded"+"\nTeacher ID: "+teacherId+"\nGraded Score: "+gradedScore+"\nDepartment: "+department+"\nYears of Experience: "+yearsOfExperience, "Success", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                    else{
                                        showError(gradeAssignPanel, "Assignment not graded. The department must match the lecturer's and at least 5 years of experience are needed.");
                                    }
                                }
                                catch(NumberFormatException ex){
                                    showError(gradeAssignPanel, "Please enter whole numbers only in the number fields.");
                                }
                            }
                        }
                    });
                    
                    displayButton2.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            displayLecturerInformation();
                        }
                    });
                    
                }
                showPanel(gradeAssignPanel);
            }
        });
        //panel for setting salary of tutor
        setSalaryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (salaryPanel == null) {
                    salaryPanel = new JPanel(new GridBagLayout());
                    salaryPanel.setBackground(new Color(254, 250, 246));
                    salaryPanel.setBorder(BorderFactory.createLineBorder(new Color(60, 91, 111), 25));
                    salaryPanel.setPreferredSize(new Dimension(840, 550));

                    JLabel salaryLabel = new JLabel("Set Salary");
                    salaryLabel.setFont(new Font(salaryPanel.getName(), Font.BOLD, 18));
                    
                    JLabel teacherIdLabel = new JLabel("Teacher ID:");
                    JTextField teacherIdTxt = new JTextField(10);
                    
                    JLabel newSalaryLabel = new JLabel("New Salary:");
                    JTextField newSalaryTxt = new JTextField(10);
                    
                    JLabel newIndexLabel = new JLabel("New Performance Index:");
                    JTextField newIndexTxt = new JTextField(10);
                    
                    JButton applySalaryButton = new JButton("Set Salary"); 
                    JButton displayButton3 = new JButton("Display"); 
                    
                    GridBagConstraints constraints4 = new GridBagConstraints();
                    constraints4.anchor = GridBagConstraints.WEST;
                    constraints4.insets = new Insets(10,10,10,10);
                    
                    constraints4.gridx = 0;
                    constraints4.gridy = 0;
                    salaryPanel.add(salaryLabel, constraints4);
                    
                    constraints4.gridx = 0;
                    constraints4.gridy = 1;
                    salaryPanel.add(teacherIdLabel, constraints4);

                    constraints4.gridx = 1;
                    salaryPanel.add(teacherIdTxt, constraints4);
                    
                    constraints4.gridx = 0;
                    constraints4.gridy = 2;
                    salaryPanel.add(newSalaryLabel, constraints4);

                    constraints4.gridx = 1;
                    salaryPanel.add(newSalaryTxt, constraints4);
                    
                    constraints4.gridx = 0;
                    constraints4.gridy = 3;
                    salaryPanel.add(newIndexLabel, constraints4);

                    constraints4.gridx = 1;
                    salaryPanel.add(newIndexTxt, constraints4);
                    
                    constraints4.gridx = 1;
                    constraints4.gridy = 4;
                    salaryPanel.add(applySalaryButton,constraints4);
                    
                    constraints4.gridx = 0;
                    constraints4.gridy = 4;
                    salaryPanel.add(displayButton3,constraints4);
                    
                    applySalaryButton.addActionListener(new ActionListener(){
                        public void actionPerformed(ActionEvent e){
                            if(teacherIdTxt.getText().isEmpty()|| newSalaryTxt.getText().isEmpty()|| newIndexTxt.getText().isEmpty()){
                                JOptionPane.showMessageDialog(salaryPanel,"Please fill in all the required fields.","Error dialog",JOptionPane.WARNING_MESSAGE);
                            }
                            else{
                                try{
                                    int teacherId = parseNumber(teacherIdTxt);
                                    int newSalary = parseNumber(newSalaryTxt);
                                    int newIndex = parseNumber(newIndexTxt);
                                    Teacher found = findTeacher(teacherId);
    
                                    if(!(found instanceof Tutor)){
                                        showError(salaryPanel, "No tutor was found with ID " + teacherId + ".");
                                    }
                                    else if(newSalary < 0){
                                        showError(salaryPanel, "The salary cannot be negative.");
                                    }
                                    else if(((Tutor) found).setSalary(newSalary, newIndex)){
                                        JOptionPane.showMessageDialog(salaryPanel, "Salary updated"+"\nTeacher ID: "+teacherId+"\nSalary including raise: "+((Tutor) found).getSalary(), "Success", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                    else{
                                        showError(salaryPanel, "Salary not updated. The performance index must be 6 to 10 and the tutor must work more than 20 hours.");
                                    }
                                }
                                catch(NumberFormatException ex){
                                    showError(salaryPanel, "Please enter whole numbers only in the number fields.");
                                }
                            }
                        }
                    });
                    
                    displayButton3.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            displayTutorInformation();
                        }
                    });
                }
                showPanel(salaryPanel);
            }
        });
        
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (removePanel == null) {
                    removePanel = new JPanel(new GridBagLayout());
                    removePanel.setBackground(new Color(254, 250, 246));
                    removePanel.setBorder(BorderFactory.createLineBorder(new Color(60, 91, 111), 25));
                    removePanel.setPreferredSize(new Dimension(840, 550));

                    JLabel removeLabel = new JLabel("Remove Class");
                    removeLabel.setFont(new Font(removeLabel.getName(), Font.BOLD, 18));
                    
                    JLabel infoLabel = new JLabel("Enter teacher id to REMOVE TUTOR");
                    
                    JLabel teacherIdLabel = new JLabel("Teacher ID:");
                    JTextField teacherIdTxt = new JTextField(10);
                    
                    JButton confirmRemoveButton = new JButton("Remove"); 
                    JButton displayButton4 = new JButton("Display");
                    
                    GridBagConstraints constraints5 = new GridBagConstraints();
                    constraints5.anchor = GridBagConstraints.WEST;
                    constraints5.insets = new Insets(10,10,10,10);
                    
                    constraints5.gridx = 1;
                    constraints5.gridy = 0;
                    removePanel.add(removeLabel, constraints5);
                    
                    constraints5.gridx = 1;
                    constraints5.gridy = 2;
                    //removePanel.add(infoLabel, constraints5);
                    
                    constraints5.gridx = 0;
                    constraints5.gridy = 1;
                    removePanel.add(teacherIdLabel, constraints5);
                    
                    constraints5.gridx = 1;
                    constraints5.gridy = 1;
                    removePanel.add(teacherIdTxt, constraints5);
                    
                    constraints5.gridx = 2;
                    constraints5.gridy = 1;
                    removePanel.add(confirmRemoveButton, constraints5);
                    
                    constraints5.gridx = 2;
                    constraints5.gridy = 2;
                    removePanel.add(displayButton4, constraints5);
                    
                    confirmRemoveButton.addActionListener(new ActionListener(){
                        public void actionPerformed(ActionEvent e){
                            if(teacherIdTxt.getText().isEmpty()){
                                JOptionPane.showMessageDialog(removePanel,"Please fill in all the required fields.","Error dialog",JOptionPane.WARNING_MESSAGE);
                            }
                            else{
                                try{
                                    int teacherId = parseNumber(teacherIdTxt);
                                    Teacher found = findTeacher(teacherId);
    
                                    if(!(found instanceof Tutor)){
                                        showError(removePanel, "No tutor was found with ID " + teacherId + ".");
                                    }
                                    else if(((Tutor) found).getIsCertified()){
                                        showError(removePanel, "A certified tutor cannot be removed.");
                                    }
                                    else{
                                        ((Tutor) found).removeTutor();
                                        teacher.remove(found);
                                        JOptionPane.showMessageDialog(removePanel, "Tutor removed", "Success", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                                catch(NumberFormatException ex){
                                    showError(removePanel, "Please enter whole numbers only in the number fields.");
                                }
                            }
                        }
                    });
                    
                    displayButton4.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            displayTutorInformation();
                        }
                    });
                    
                }
                showPanel(removePanel);
            }
        });

        gui_frame.getContentPane().add(gui_panel, BorderLayout.CENTER);
        gui_frame.setVisible(true);
        
    }
    //shows the given panel in place of the open one, or closes it if it is already open
    private void showPanel(JPanel panel) {
        boolean alreadyOpen = (currentPanel == panel);
        if (currentPanel != null) {
            gui_frame.getContentPane().remove(currentPanel);
            currentPanel = null;
        }
        if (!alreadyOpen) {
            gui_frame.getContentPane().add(panel, BorderLayout.EAST);
            currentPanel = panel;
        }
        gui_frame.revalidate();
        gui_frame.repaint();
    }
    //returns the teacher with the given id, or null if there is none
    private Teacher findTeacher(int teacherId) {
        for (Teacher teacherObj : teacher) {
            if (teacherObj.getTeacherId() == teacherId) {
                return teacherObj;
            }
        }
        return null;
    }
    //reads a whole number from a text field, throws NumberFormatException if it is not one
    private int parseNumber(JTextField field) {
        return Integer.parseInt(field.getText().trim());
    }
    private void showError(JPanel panel, String message) {
        JOptionPane.showMessageDialog(panel, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    //display lecturer method
    public void displayLecturerInformation() {
        JFrame lecturerFrame = new JFrame("Lecturer Information");
        lecturerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        lecturerFrame.setSize(400, 400);

        JTextArea lecturerTextArea = new JTextArea(20, 60);
        lecturerTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(lecturerTextArea);
        lecturerFrame.getContentPane().add(scrollPane);

        StringBuilder displayText = new StringBuilder("Lecturer Information:\n\n");
        for (Teacher teacherObj : teacher) {
            if (!(teacherObj instanceof Lecturer)) {
                continue;
            }
            Lecturer lecturer = (Lecturer) teacherObj;
            displayText.append("Teacher Id: ").append(teacherObj.getTeacherId()).append("\n");
            displayText.append("Teacher Name: ").append(teacherObj.getTeacherName()).append("\n");
            displayText.append("Address: ").append(teacherObj.getAddress()).append("\n");
            displayText.append("Working Type: ").append(teacherObj.getWorkingType()).append("\n");
            displayText.append("Employment Status: ").append(teacherObj.getEmploymentStatus()).append("\n");
            displayText.append("Working Hours: ").append(teacherObj.getWorkingHours()).append("\n");
            displayText.append("Department: ").append(lecturer.getDepartment()).append("\n");
            displayText.append("Years Of Experience: ").append(lecturer.getYearsOfExperience()).append("\n\n");
        }
        lecturerTextArea.setText(displayText.toString());
        lecturerFrame.setVisible(true);
    }
    //display tutor method
    public void displayTutorInformation() {
        JFrame displayFrame = new JFrame("Tutor Information");
        displayFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        displayFrame.setSize(400, 400);

        JTextArea displayTextArea = new JTextArea(20, 60);
        displayTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayTextArea);
        displayFrame.getContentPane().add(scrollPane);
        
        StringBuilder displayText = new StringBuilder("Tutor Information:\n\n");
        for (Teacher teacherObj : teacher) {
            if (!(teacherObj instanceof Tutor)) {
                continue;
            }
            Tutor tutor = (Tutor) teacherObj;
            displayText.append("Teacher Id: ").append(teacherObj.getTeacherId()).append("\n");
            displayText.append("Teacher Name: ").append(teacherObj.getTeacherName()).append("\n");
            displayText.append("Address: ").append(teacherObj.getAddress()).append("\n");
            displayText.append("Working Type: ").append(teacherObj.getWorkingType()).append("\n");
            displayText.append("Employment Status: ").append(teacherObj.getEmploymentStatus()).append("\n");
            displayText.append("Working Hours: ").append(teacherObj.getWorkingHours()).append("\n");
            displayText.append("Salary: ").append(tutor.getSalary()).append("\n");
            displayText.append("Specialization: ").append(tutor.getSpecialization()).append("\n");
            displayText.append("Academic Qualification: ").append(tutor.getAcademicQualifications()).append("\n");
            displayText.append("Performance Index: ").append(tutor.getPerformanceIndex()).append("\n\n");
        }
        displayTextArea.setText(displayText.toString());
        displayFrame.setVisible(true);
    }
    public static void main(String[] args) {
        new teacherGUI();
    }
}
