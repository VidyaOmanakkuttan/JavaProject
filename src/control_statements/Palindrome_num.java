package control_statements;

public class Palindrome_num {

	public static void main(String[] args) {
		 int r,sum=0,temp;    
		  int n=454;//It is the number variable to be checked for Palindrome  
		  
		  temp=n;    //n=454    //n=45   //n=4   //n=0.4
		  while(n>0)   //n>0    //n>0    //n>0   //n<0----exit while loop
		  {    
		   r=n%10;  //r=454%10=4  //r=45%10=5    //r=4%10=4
		   sum=(sum*10)+r;   //sum=0*10 +4 =4   //sum=4*10 +5=45    //sum=45*10+4=454
		   n=n/10;    //454/10=45   //45/10=4  //4/10=.4
		  }    
		  if(temp==sum)    
		   System.out.println("palindrome number ");    
		  else    
		   System.out.println("not palindrome");   

	}

}
