package subclass;

 class person {
	 
	  String name;
	  int age;
	  
	  public person (String name,int age) {
		  this.name = name;
		  this.age = age;
	  }
 
	  public void displayPersonDetails(){
		  System.out.println("Name: " + name);
		  
		  System.out.println("Age: " + age);
	  }
	    }
 class Employee extends person{
	 String employeeID;
	 double salary;
	 
	 public Employee (String name, int age, String employeeID, double salary) {
		 
		 super(name,age);
		 this.employeeID = employeeID;
		 this.salary = salary;
	 }
	 
	 public void displayEmployeeDetails() {
		 
		 displayPersonDetails();
		 System.out.println("EmployeeID: " + employeeID);
		 System.out.println("Salary: ₹" + salary);
		 
		 
	 }
 	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Employee emp = new Employee("Saravanan", 25,"E966",50000);
           
           emp.displayEmployeeDetails();
	}
	}

