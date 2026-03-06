import java.io.*;

//create a picture with a data set of numbers numbers

public class Lab7
{
    public static void twoD(String fname) throws IOException
    {
        //input file
        BufferedReader br=new BufferedReader(new FileReader(fname));

        //set the rows and columns
        int rows=0;
        int col=0;

        //get the amount of rows from the first two numbers in the data set
        for(int i=0; i<2; i++)
        {
            int ch=br.read()-48;
            rows=rows*10+ch;
            
        }

        //get the amount of columns from the second two numbers in the data set
        for(int i=0; i<2; i++)
        {
            int ch=br.read()-48;
            col=col*10+ch;
        }

        //set new array to arrange the numbers into rows and columns
        int ar[][]=new int[rows][col];

        System.out.println("Raw data in table format: ==================");

        //input the numbers from the data set to the row column format
        for(int i=0; i<ar.length; i++)
        {
            for(int j=0; j<ar[i].length; j++)
            {
                int ch=br.read()-48;

                ar[i][j]=ch;
                System.out.print(ar[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("Converted to 'pixels': ====================");

        //create new array in the column row format, in a boolean to give either true of false
        //this allows an easier transition to the char array
        boolean bar[][]=new boolean[rows][col];

        for(int i=0; i<ar.length; i++)
        {
            for(int j=0; j<ar[i].length; j++)
            {
                bar[i][j]=ar[i][j]>=5;
            }
        }

        //create array that will hold the "picture"
        //will give an 'X' if the digit is greater than 5
        //otherwise will give ' '
        char chr[][]= new char[rows][col];
        char x='X';
        char empty=' ';

        for(int i=0; i<ar.length; i++)
        {
            for(int j=0; j<ar[i].length; j++)
            {
                if(bar[i][j]==true)
                {
                    chr[i][j]=x;
                }
                else
                {
                    chr[i][j]=empty;
                }
                System.out.print(chr[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("Filtered out noise: ==========================");

        //this cleans up the out of place characters
        //if there is an 'X' with no surrounding X's it will be eliminated
        //if there is an ' ' with no surrounding spaces it will be eliminated
        for(int i=1; i<ar.length-1; i++)
        {
            for(int j=1; j<ar[i].length-1; j++)
            {
                int c=0;

                if(bar[i][j]!=bar[i+1][j+1])
                {
                    c++;
                }
                if(bar[i][j]!=bar[i][j+1])
                {
                    c++;
                }
                if(bar[i][j]!=bar[i][j-1])
                {
                    c++;
                }
                if(bar[i][j]!=bar[i-1][j-1])
                {
                    c++;
                }
                if(bar[i][j]!=bar[i-1][j])
                {
                    c++;
                }
                if(bar[i][j]!=bar[i-1][j+1])
                {
                    c++;
                }
                if(bar[i][j]!=bar[i+1][j-1])
                {
                    c++;
                }
                if(bar[i][j]!=bar[i+1][j])
                {
                    c++;
                }
                if(c>=8)
                {
                    bar[i][j]=!bar[i][j];
                }
                
            }
        }
        for(int i=0; i<ar.length; i++)
        {
            for(int j=0; j<ar[i].length; j++)
            {
                if(bar[i][j]==true)
                {
                    chr[i][j]=x;
                }
                else
                {
                    chr[i][j]=empty;
                }
                System.out.print(chr[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String args[]) throws IOException
    {
        if (args.length==0)
        {
            System.out.println("usage: java Lab7 FILENAME");
            System.exit(0);
        }
        twoD(args[0]);
    }
}
