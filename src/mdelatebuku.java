
import java.io.*;
import java.util.StringTokenizer;

public class mdelatebuku {
    public static void delatebuku() throws IOException {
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

            System.out.println("list buku");
            mtampilkandata.tampilkandata();

            System.out.print("masukan data nomor berapa yang ingin anda hapus = ");
            int numdelate = configscanner.terminalInput.nextInt();
            configscanner.terminalInput.nextLine();

            int entrycount = 0;
            String data;
            boolean isDataFound = false;

            while ((data = bufferinput.readLine()) != null) {
                entrycount++;
                boolean mauDiDelete = false;
                
                if (entrycount == numdelate) {
                    isDataFound = true;
                    StringTokenizer ST = new StringTokenizer(data, ",");
                    System.out.println("\ndata yang ingin anda hapus");
                    System.out.println("==========================");
                    System.out.println("primary key = " + ST.nextToken());
                    System.out.println("tahun       = " + ST.nextToken());
                    System.out.println("penulis     = " + ST.nextToken());
                    System.out.println("penerbit    = " + ST.nextToken());
                    System.out.println("judul       = " + ST.nextToken());
                    mauDiDelete = mgetyesorno.getyesorno("apakah anda yakin data ini sesuai? ");
                }

                if (!mauDiDelete) {
                    bufferoutput.write(data);
                    bufferoutput.newLine();
                } else {
                    System.out.println("data anda berhasil dihapus");
                }
            }

            if (!isDataFound) {
                System.err.println("Buku tidak ditemukan");
            }
            bufferoutput.flush();

        } finally {
            if (bufferinput != null) bufferinput.close();
            if (fileinput != null) fileinput.close();
            if (bufferoutput != null) bufferoutput.close();
            if (fileoutput != null) fileoutput.close();
        }

        database.delete();
        if(temporarydatabase.renameTo(database)){
            System.out.println("berhasil");
        }else {
            System.err.println("gagal");
        };
    }
}
