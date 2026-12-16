import java.io.*;

class LowerCaseReader extends FilterReader {
    LowerCaseReader(Reader r) {
        super(r);
    }

    public int read() throws IOException {
        int ch = super.read();
        if (ch == -1)
            return -1;
        return Character.toLowerCase((char) ch);
    }
}

public class DecoratorDemo {
    public static void main(String args[]) throws Exception {
        File file = new File("input.txt");
        FileWriter fw = new FileWriter(file);
        fw.write("HELLO WORLD! JAVA I/O DECORATOR CONVERTING UPPERCASE TO LOWERCASE.");
        fw.close();

        FileReader fr = new FileReader("input.txt");
        LowerCaseReader lr = new LowerCaseReader(fr);
        int ch;
        while ((ch = lr.read()) != -1) {
            System.out.print((char) ch);
        }
        System.out.println();
        lr.close();
    }
}
