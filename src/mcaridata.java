import java.io.File;
import java.io.IOException;

public class mcaridata {
  public static void caridata() throws IOException {

        // cek database ada atau tidak
        try {
            File file = new File("database.txt");
        } catch (Exception e) {
            System.err.println("data tidak tersedia");
            System.err.println("silahkan tambah data");
            return;
        }

        // ambil keyword dari user
        System.out.print("masukan keyword anda = ");
        String caristr = configscanner.terminalInput.next();

        String[] keyword = caristr.split("\\s+");

        // cek keyword di dataase
        mcekbukudidatabase.cekbukudidatabase(keyword, true);

    }
  
}
