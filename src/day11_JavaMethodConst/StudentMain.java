package day11_JavaMethodConst;

public class StudentMain {

	public static void main(String[] args) {
		 
		//Student stu = new Student();
		
		//using object reference variable
	/*	stu.sid=101;
		stu.sname="Carl";
		stu.grad='B';
		stu.printData();
	*/	
		//using method
		//stu.SetData(101,"Scott",'A');
		//stu.printData();
		
		//Using constructor
		Student stu = new Student(101,"Pradeep",'A');
		stu.printData();
		
	}

}
