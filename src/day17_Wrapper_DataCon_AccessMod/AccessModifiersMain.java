package day17_Wrapper_DataCon_AccessMod;

public class AccessModifiersMain {

	public static void main(String[] args)
	{
		AccessModifiers am= new AccessModifiers();
		
		System.out.println(am.w);  // ✅ public variable
		am.m4();				   // ✅ default method, accessible in same class
		
		System.out.println(am.y);  // ✅ protected: allowed in same package
		am.m2();				   // ✅ protected method
		
		System.out.println(am.z);  // ✅ default variable
		am.m3();				   // ✅ default method
		
		/*
		System.out.println(am.x);  // ❌ private: cannot access from outside
		am.m1;					   // ❌ private: cannot access from outside
		*/
		
		
		
	}

}
