package assignment;

public class MatrixMultiplication {

	public static void main(String[] args)
	{
		int a[][]={{1,-1,1},{0,2,2},{6,3,-5}};    
		int b[][]={{0,1,-1},{4,2,3},{-3,0,0}};    
		    
		//creating another matrix to store the multiplication of two matrices    
		int c[][]=new int[3][3];    
		    
		//multiplying and printing multiplication of 2 matrices    
		for(int i=0;i<3;i++){    
		for(int j=0;j<3;j++){    
		c[i][j]=0;      
		for(int k=0;k<3;k++)      
		{      
		c[i][j]+=a[i][k]*b[k][j];      
		}  
		System.out.print(c[i][j]+" ");  //printing matrix element  
		}  
		System.out.println();    
		}    

	}

}
