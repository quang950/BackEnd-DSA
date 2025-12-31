package AbstractionS;

public class fullTimeEmployee extends Employee{
    private double monthSalary;

    public fullTimeEmployee(String name , double monthSalary){
        super(name);
        this.monthSalary = monthSalary;
    }
    
    public double monthSalary(){
        return monthSalary;
    }

    public void setmonthSalary(Double monthSalary){
        if (monthSalary > 0 ){
            this.monthSalary = monthSalary;
        }
    }
    @Override
    public double getSalary(){
        return monthSalary;
    }

}
