import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class mambilnoentry {
  public static long ambilnoentry(String penulis, String tahun) throws IOException {
        FileReader fileReader = null;
        BufferedReader bufferinput = null;
        long entry = 0;

        try {
            fileReader = new FileReader("database.txt");
            bufferinput = new BufferedReader(fileReader);
            String data = bufferinput.readLine();
            Scanner dataScanner;
            String primarykey;

            while (data != null) {
                dataScanner = new Scanner(data);
                dataScanner.useDelimiter(",");
                primarykey = dataScanner.next();
                dataScanner = new Scanner(primarykey);
                dataScanner.useDelimiter("_");

                penulis = penulis.replaceAll("\\s+", "");

                if (penulis.equalsIgnoreCase(dataScanner.next()) && tahun.equalsIgnoreCase(dataScanner.next())) {
                    entry = dataScanner.nextInt();
                }
                data = bufferinput.readLine();
            }
        } finally {
            if (bufferinput != null) {
                bufferinput.close();
            }
            if (fileReader != null) {
                fileReader.close();
            }
        }

        return entry;
    }
}
