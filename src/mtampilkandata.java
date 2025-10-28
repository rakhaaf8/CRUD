import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class mtampilkandata {
  public static void tampilkandata() throws IOException {

        try (BufferedReader bufferReader = new BufferedReader(new FileReader("database.txt"))) {

            System.out.println(
                    "\n| No |\tTahun |\tPenulis                |\tPenerbit               |\tJudul Buku");
            System.out.println(
                    "--------------------------------------------------------------------------------------------------------------------------");

            String data;
            int jumlahdata = 1;

            while ((data = bufferReader.readLine()) != null) {
                StringTokenizer stringtoken = new StringTokenizer(data, ",");
                stringtoken.nextToken(); // Primary Key

                System.out.printf("| %2d |\t%4s  |\t%-20s   |\t%-20s   |\t%s%n", 
                //d = int, s= string, f = float/double, .2 = 2 angka di belakang koma, b= boolean, 
                        jumlahdata,
                        stringtoken.nextToken(), // Tahun
                        stringtoken.nextToken(), // Penulis
                        stringtoken.nextToken(), // Penerbit
                        stringtoken.nextToken() // Judul
                );
                jumlahdata++;
            }

            System.out.println("--------------------------------------------------------------------------------------------------------------------------");

        } catch (FileNotFoundException e) {
            System.err.println("\nDatabase tidak ditemukan");
            System.err.println("Silahkan tambah data terlebih dahulu");
        }
    }
}
