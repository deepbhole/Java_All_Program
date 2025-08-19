package day10_JavaConcepts;

public class EmployeeMain {

	public static void main(String[] args) 
	{
		ClassEmployee emp1 = new ClassEmployee();
		emp1.eid=101;
		emp1.ename="John";
		emp1.job="QA Engineer";
		emp1.sal=90000;
		emp1.display();
		
		ClassEmployee emp2 = new ClassEmployee();
		emp2.eid=102;
		emp2.ename="Scott";
		emp2.job="DB Engineer";
		emp2.sal=80000;
		emp2.display();
		

	}

}
