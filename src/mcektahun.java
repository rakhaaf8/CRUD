import java.io.IOException;
import java.time.Year;

public class mcektahun {
    
    public static String cektahun() throws IOException {
        String tahun1 = "";
        boolean tahunvalid = false;
        
        while (!tahunvalid) {
            tahun1 = configscanner.terminalInput.nextLine();
            try {
                Year.parse(tahun1);
                tahunvalid = true;
            } catch (Exception e) {
                System.err.println("format tahun salah, (YYYY)");
                System.out.print("silahkan masukan tahun terbit lagi = ");
            }
        }
        return tahun1;
    }
}