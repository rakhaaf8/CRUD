import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.StringTokenizer;

public class mubahdatabuku {
   public static void ubahdatabuku() throws IOException {
    File database = new File("database.txt");
    File temporarydatabase = new File("temporartDB.txt");
    FileReader fileinput = null;
    BufferedReader bufferinput = null;
    FileWriter fileoutput = null;
    BufferedWriter bufferoutput = null;

    try {
        fileinput = new FileReader(database);
        bufferinput = new BufferedReader(fileinput);
        fileoutput = new FileWriter(temporarydatabase);
        bufferoutput = new BufferedWriter(fileoutput);

        // Tampilkan data
        System.out.println("\nlist buku");
        mtampilkandata.tampilkandata();

        // Ambil input user
        System.out.print("\nmasukan data nomor berapa yang ingin anda ubah = ");
        int numUpdate = configscanner.terminalInput.nextInt();
        // terminalinput.nextLine();

        // Looping
        String data;
        int entrycount = 0;
        
        while ((data = bufferinput.readLine()) != null) {
            entrycount++;
            StringTokenizer ST = new StringTokenizer(data, ",");

            if (entrycount == numUpdate) {
                System.out.println("\ndata yang ingin anda ubah");
                System.out.println("==========================");

                String primaryKey = ST.nextToken();
                System.out.println("primary key = " + primaryKey);
                System.out.println("tahun       = " + ST.nextToken());
                System.out.println("penulis     = " + ST.nextToken());
                System.out.println("penerbit    = " + ST.nextToken());
                System.out.println("judul       = " + ST.nextToken());

                boolean inginUpdate = mgetyesorno.getyesorno("apakah anda ingin mengubah data ini? ");

                if (inginUpdate) {
                    //input data baru dari user
                    System.out.println("\nsilahkan masukan input data yang baru");
                    // configscanner.terminalInput.nextLine();
                    System.out.println("=========================================");
                    System.out.print("silahkan masukan nama penulis  = ");
                    String penulis = configscanner.terminalInput.nextLine();
                    System.out.print("silahkan masukan nama penerbit = ");
                    String penerbit = configscanner.terminalInput.nextLine();
                    System.out.print("silahkan masukan judul         = ");
                    String judul = configscanner.terminalInput.nextLine();
                    System.out.print("silahkan masukan tahun terbit  = ");
                    String tahun = mcektahun.cektahun();

                    String dataBaru = primaryKey + "," + tahun + "," + penulis + "," + penerbit + "," + judul;
                    
                    bufferoutput.write(dataBaru);
                    bufferoutput.newLine();
                } else {
                    bufferoutput.write(data);
                    bufferoutput.newLine();
                }
            } else {
                bufferoutput.write(data);
                bufferoutput.newLine();
            }
        }
        bufferoutput.flush();

    } finally {
        if (bufferinput != null) bufferinput.close();
        if (fileinput != null) fileinput.close();
        if (bufferoutput != null) bufferoutput.close();
        if (fileoutput != null) fileoutput.close();
    }
    
    // rename
    database.delete();

    if(temporarydatabase.renameTo(database)){
        System.out.println("\nData berhasil diubah.");
    }else {
        System.err.println("\ndata gagal diubah.");;
    };

}
}
