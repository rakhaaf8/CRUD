import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class mcekbukudidatabase {
   public static boolean cekbukudidatabase(String[] keywords, boolean isdisplay) throws IOException {
        FileReader fileinput = null;
        BufferedReader bufferedreader = null;
        boolean isexist = false;

        try {
            fileinput = new FileReader("database.txt");
            bufferedreader = new BufferedReader(fileinput);

            String data = bufferedreader.readLine();
            int jumlahdata = 0;

            while (data != null) {
                // cek keyword dalam baris
                isexist = true;

                for (String keyword : keywords) {
                    isexist = isexist && data.toLowerCase().contains(keyword.toLowerCase());
                }

                if (isexist) {
                    if (isdisplay) {
                        jumlahdata++;
                        StringTokenizer stringtoken = new StringTokenizer(data, ",");
                        stringtoken.nextToken();
                        System.out.printf("| %d  |", jumlahdata);
                        System.out.printf("\t%4s  ", stringtoken.nextToken());
                        System.out.printf("|\t%-20s   ", stringtoken.nextToken());
                        System.out.printf("|\t%-20s   ", stringtoken.nextToken());
                        System.out.printf("|\t%s   ", stringtoken.nextToken());
                        System.out.println("\n");
                    } else {
                        break;
                    }
                }

                data = bufferedreader.readLine();
            }
        } finally {
            if (bufferedreader != null) {
                bufferedreader.close();
            }
            if (fileinput != null) {
                fileinput.close();
            }
        }

        return isexist;
    }
}
