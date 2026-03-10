package encapsulation;

public class Test2 {
private int id ;
private String empname;
private Double salary;


public void setId(int id) {
	this.id=id;
}

public void setEmpname(String empname) {
	this.empname=empname;
}

public void setSalary(double salary) {
	this.salary=salary;
}
	public int getId() {
		return id;
		
	}
  public String getEmpname() {
	  return empname;
  }
  public double getSalary() {
	  return salary;
  }
  
  
	
}

