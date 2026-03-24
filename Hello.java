import java.io.*;

class Hello {
    public static void main(String args[]) throws IOException {

        String name = "Hello Bellam";

        BufferedWriter hellofile = new BufferedWriter(new FileWriter("Hello.txt"));

       
        hellofile.write(name);
       
        hellofile.close();

        System.out.println("Hello file is generated");
}
    
}