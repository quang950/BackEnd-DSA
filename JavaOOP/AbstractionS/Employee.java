package AbstractionS;

public abstract class Employee {
    private String name;

    public Employee(String name){
        this.name= name;
    }
    public String getName(){
        return name;
    }

    public abstract double getSalary();

    public void info(){
        System.out.println("Ten: "+name + "luong: "+ getSalary());
    }
}
