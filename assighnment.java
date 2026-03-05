import java.util.Scanner;

class Main {
    public static void main(String[] args) {
	
        System.out.println("enter total no of rows:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
          System.out.println("enter total no of colum:");
        int b= sc.nextInt();
        c=a+1;
        d=b+1;
        for(e=0;e<c;e++);
        for(f=0;f<d;f++);{
        int[e][f]A =  sc.nextInt();
        
        
        System.out.print(" "+A[e][f]);
        }
             
         
             
            
             
    
             
             
          System.out.println("enter total no of rows:");
        Scanner sc = new Scanner(System.in);
        int g = sc.nextInt();
          System.out.println("enter total no of colum:");
        int h= sc.nextInt();
        i=g+1;
        j=h+1;
          for(k=0;k<i;k++);
        for(l=0;l<j;l++);{
        int[k][l]B =  sc.nextInt();
         
        
        System.out.print(" "+B[k][l]);}
        
        

        if(a==g&&b==h)
     {        
             for(X=0;X<c;X++);
             for(Y=0;Y<d;Y++);
             int [][]C=A[X][Y]+B[X][Y];
			 System.out.print(" "+C[][])
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
         
        
    
             if(a==g&&b==h){
    
             c=a+1;
             d=b+1;
             for(Y=0;Y<d;Y++);
             for(X=0;X<c;X++);
             int [][]D=A[X][Y]+B[X][Y]
             }
             
         
    
    
             
           \\diognal  
              for(X=0;X<c;X++);
             {  Y=0
                   sum=sum+A[X][Y]
              Y++;
                 System.out.print(sum);}
             
             
             
         
    
              for(X=0;X<G;X++);
             {  Y=0
                   sum=sum+B[X][Y]
              Y++;
                 System.out.print(sum);
             }
     
     \\reverse diognal
     
           for(x=0;x<c;x++)
           {
           sum=sum+A[x][b]
              b--;
                System.out.print(sum); 
             }
        
        
           for(x=0;x<c;x++)
           {
           sum=sum+B[x][h]
              h--;
                 System.out.print(sum);
             }
        