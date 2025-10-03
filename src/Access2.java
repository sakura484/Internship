import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Access2 {
    public static byte[] NoPS= {-106, 72, -20, 55, 77, -9, -100, -6, -42, -19, 40, -26,
            3, 5, -118, 96, 68, 39, 123, 54, -27, -63, -33, -79,
            103, 71, 19, 67, -33, 28, -79, 51, 36, -46, 121, 91,
            -126, 6, 124, 42, -93, -32, 124, -103, 16, 31, -104, -3
    };
    public static int[]  compare= {-106, -20, 77, -100, -42, 40, 3, -118, 68, 123, -27, -33,
            103, 19, -33, 36, 121, -126, 124, -93, 124, 16, -104};

    /*public static void ByteToBinary (byte[] a){

        for(int i=0; i<a.length; i++)
        {
            if(a[i]<0)
            {

            }else{

            }

        }
       }
    */
    public static int[] Extract (byte[] a){ //a=bytes
        int[] Extract = new int[48]; //at the end is 0,0,0,0,0,0,0
        int index=0;
        for(int i=0; i<48; i++)
        {
            if(a[66+i]!=NoPS[i])
            {
                Extract[index]=a[66+i];
                index++;
            }
        }
        int[] temp= new int[index];
        for(int j=0;j<index; j++)
        {
            temp[j]=Extract[j];
        }
        return temp;
    }

    public static int[] XOR (int[] a)//a=temp
    {
        /*String[] PS= new String[a.length];
        for(int i=0; i<a.length; i++)
        {
            PS[i]=String.format("%8s", Integer.toBinaryString(a[i])).replace(' ', '0');
        }
        int[] PSint=new int[a.length];
        for(int i=0; i<a.length; i++)
        {
            PSint[i]=Integer.parseInt(PS[i],2); //string to integer
        }
        int[] result= new int[a.length];
        for(int i=0; i<a.length;i++)
        {
            result[i]=PSint[i]^compare[i];
        }
        return result;
        */
        int[] resultInt =new int[a.length];
        for(int i=0; i<a.length;i++)
        {
            resultInt[i]=a[i]^compare[i];
        }
        return resultInt;
    }

    public static String outputPS(int[] a) //a=resultInt
    {
        char[] store=new char[a.length];
        for(int i=0; i<a.length;i++)
        {
            char temp=(char)a[i];
            store[i]=temp;
        }
        String result="";
        for(int i=0; i<a.length;i++)
        {
            result=result+Character.toString(store[i]);
        }
        return result;
    }


    public static void main(String[] arg) {
        String filepath = "C:\\Users\\User\\Downloads\\Today.mdb";

        Path file = Paths.get(filepath);

        try{ byte[] bytes = Files.readAllBytes(file);
            System.out.println("success");
            System.out.print("The password is ");
            System.out.print(outputPS(XOR(Extract(bytes))));


            //System.out.println(Arrays.toString(bytes));
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        catch(IOException e){
            System.out.println("Something went wrong");
        }
    }
}
