import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class mtambahdata {
  public static void tambahdata() throws IOException {
        FileWriter inputuser = null;
        BufferedWriter bufferwriter = null;

        try{
            inputuser = new FileWriter("database.txt", true);
            bufferwriter = new BufferedWriter(inputuser);
        // mengambil input dari user
        String penulis, tahun, penerbit, judul;

        configscanner.terminalInput.nextLine();
        System.out.print("silahkan masukan nama penulis  = ");
        penulis = configscanner.terminalInput.nextLine();
        System.out.print("silahkan masukan nama penerbit = ");
        penerbit = configscanner.terminalInput.nextLine();
        System.out.print("silahkan masukan judul         = ");
        judul = configscanner.terminalInput.nextLine();
        System.out.print("silahkan masukan tahun terbit  = ");
        tahun = mcektahun.cektahun();

        // cek buku di database
        String[] keyword = { tahun + "," + penulis + "," + penerbit + "," + judul };

        boolean isexist = mcekbukudidatabase.cekbukudidatabase(keyword, false);

        if (!isexist) {
            long noentry = mambilnoentry.ambilnoentry(penulis, tahun) + 1;
            String namatanpaspasi = penulis.replaceAll("\\s+", "");
            String primarykey = namatanpaspasi + "_" + tahun + "_" + noentry;
            System.out.println("\n------------data anda sebagai berikut------------");
            System.out.println("-------------------------------------------------");
            System.out.println("primary key    = " + primarykey);
            System.out.println("tahun          = " + tahun);
            System.out.println("nama penulis   = " + penulis);
            System.out.println("nama penerbit  = " + penerbit);
            System.out.println("judul buku     = " + judul);

            boolean istambah = mgetyesorno.getyesorno("apakah anda ingin menambahkan data ini?");

            if (istambah) {
                bufferwriter.newLine();
                bufferwriter.write(primarykey + "," + tahun + "," + penulis + "," + penerbit + "," + judul);
                bufferwriter.flush();
            }
        } else {
            System.out.println("\n-----------------------------------");
            System.out.println("data buku yang anda input sudah ada");
            System.out.println("-----------------------------------");
            mcekbukudidatabase.cekbukudidatabase(keyword, true);
        }
    } finally{

        if (inputuser!=null) {
            inputuser.close();
        }
        if (bufferwriter!=null) {
            bufferwriter.close();
        }
    }
    }
}
