import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class  ProductWriter {
    public static void main(String[] args)
    {
        /* The array list that will hold the data put into it */

        ArrayList<Product> product = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\ProductTestData.txt");



        /* to make sure the while is done */

        boolean done = false;

        /*
        a.	ID (a String as before in Person)
        b.	Name (a String)
        c.	Description (a String a short sentence)
        d.	Cost (This is currency so it will be a Java double
         */

        /* personRec will hold the records before being put into the array list */


        String ID = "";
        String name = "";
        String description = "";
        double cost = 0;


        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter the ID [6 digits]");
            name = SafeInput.getNonZeroLenString(in, "Enter the name");
            description = SafeInput.getNonZeroLenString(in, "Enter the description");
            cost = SafeInput.getDouble(in, "Enter the Cost");


            Product p = new Product(ID, name, description, cost);
            product.add(p);
            done = SafeInput.getYNConfirm(in, "Are you done? ");
        }while (!done);



        try
        {
            // Typical java pattern of inherited classes
            // we wrap a BufferedWriter around a lower level BufferedOutputStream
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            // Finally can write the file LOL!

            for(Product rec : product)
            {
                writer.write(rec.toCSV());  // stupid syntax for write rec
                // 0 is where to start (1st char) the write
                // rec. length() is how many chars to write (all)
                writer.newLine();  // adds the new line

            }
            writer.close(); // must close the file to seal it and flush buffer
            System.out.println("Data file written!");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        }
}

