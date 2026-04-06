import java.util.Date;
public class Employee{
    private String firstName;
    private String lastName;
    private Date birthDate;
    private Date hireDate;
    
    public Employee(String first , String last , Date dateOfBirth ,Date DateOfHire) {
    firstName = first;
    lastName = last;
    birthDate = dateOfBirth;
    hireDate = DateOfHire;
        
    }
    public String toString(){
        return String.format("%s , %s hired :%s birthday: %s", lastName, firstName, hireDate , birthDate);
    }
   
    public static void main (String []args){
        Date birth = new Date(01,1,2000);
        Date hire = new Date(12,10,2024);
        Employee employee = new Employee("Norah","Fattah",birth,hire);
        System.out.println(employee);
    
}
}