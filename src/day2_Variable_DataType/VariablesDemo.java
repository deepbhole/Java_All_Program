package day2_Variable_DataType;

public class VariablesDemo 
{

	public static void main(String[] args) 
	{
		/*
		int a;        //Declaration of variable
		a=100;        //Assignment of value to variable
		
		int a=100;   //Declaration + Assignment
		System.out.println(a);    //100
		
		a=200;
		System.out.println(a);  //Get the new value of variable a
		*/
		
		//Approach 1 - if all the variable belongs to different data type
		/*
		 int a=-100;
		 int b=200;
		 int c=300;
		 */
		
		//Approach 2 - if all the variable are belongs to same data type
		/*
		 int a,b,c;
		 a=100;
		 b=200;
		 c=300;
		 */
		
		//Approach 3 - if all the variable are belongs to same data type
		int a=100,b=200,c=300;
		System.out.println("The value to a is:" +a);
		System.out.println("The value to b is:" +b);
		System.out.println("The value to c is:" +c);
		
		System.out.println(a+" "+b+" "+c);   //100 200 300
	}

}
