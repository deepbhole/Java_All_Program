package day11_JavaMethodConst;

public class Student {
	
	int sid;
	String sname;
	char grad;
	
	void printData()
	{
		System.out.println(sid+" "+sname+" "+grad);
	}
	
	void SetData(int id, String name, char gr)
	{
		sid=id;
		sname=name;
		grad=gr;
	}
	
	Student(int id, String name, char gr)
	{
		sid=id;
		sname=name;
		grad=gr;
		
	}

}
