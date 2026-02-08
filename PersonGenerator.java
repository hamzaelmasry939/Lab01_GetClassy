import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {
    public static void main(String[] args)
    {
        /* The array list that will hold the data put into it */

        ArrayList<Person> people = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\personData.txt");



        /* to make sure the while is done */



        /*
        a. ID (a String)
        b. FirstName
        c. LastName
        d. Title (a string like Mr., Mrs., Ms., Dr., etc.)
        e. YearOfBirth (an int)
         */

        /* personRec will hold the records before being put into the array list */


        String ID = "";
        String firstName = "";
        String lastName = "";
        String title = "";
        int YOB = 0;
        boolean done = false;

        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter the ID [6 digits]");
            firstName = SafeInput.getNonZeroLenString(in, "Enter the first name");
            lastName = SafeInput.getNonZeroLenString(in, "Enter the last name");
            title = SafeInput.getNonZeroLenString(in, "Enter the title");
            YOB = SafeInput.getRangedInt(in, "Enter the date of birth", 1940, 2010);

            // To create the person and store the data from the prompt

            Person p = new Person(ID, firstName, lastName, title, YOB);
            people.add(p);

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

            for(Person p : people)
            {
                writer.write(p.toCSV());
                writer.newLine();
            }
            writer.close();
            System.out.println("Data file written!");

        }
        catch (IOException e)
        {
            e.printStackTrace();
        }


    }
}
