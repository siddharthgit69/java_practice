import java.io.*;
public class test{
    public static void main(String args[])throws IOException{
        BufferedReader  br = new BufferedReader(
            new InputStreamReader(System.in)
        );
    
    System.out.print("Enter Your Name: ");
    String name = br.readLine();
    System.out.print("Your Name = "+name);
}

}

