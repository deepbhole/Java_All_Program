package day9_StringBuilder;

public class CountOccuranceOfChar {

	public static void main(String[] args) {
		
		String str = "Sheetal";
		
		int total_count = str.length();
		System.out.println(total_count);
		
		int rmv = str.replace("e","").length();
		System.out.println(rmv);
		
		int count = total_count - rmv;
		System.out.println("Number of Occurance of char a is:" + count);
		/*
		String input = "abcd";

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            // Print the character (i + 1) times
            for (int j = 0; j <= i; j++) {
                System.out.print(ch);
            }
        }
      */  
        String s1="pradeep";
        int len = s1.length();
        boolean[] len1 = new boolean[s1.length()];
        
        for(int i=0; i<len; i++)
        {
        	if(len1[i])
        	{
        		continue;
        	}
        	char ch = s1.charAt(i);
            int count1 = 1;  
            
            for(int j=i+1; j<len; j++)
            {
            	if(s1.charAt(j)==ch)
            	{
            		count1++;
            		len1[j]=true;
            	}
            }
              System.out.println(ch + " = " + count1);        
        }	

	}

}
