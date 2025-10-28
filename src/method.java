// import java.io.BufferedReader;
// import java.io.BufferedWriter;
// import java.io.File;
// import java.io.FileNotFoundException;
// import java.io.FileReader;
// import java.io.FileWriter;
// import java.io.IOException;
// import java.time.Year;
// import java.util.Scanner;
// import java.util.StringTokenizer;

// public class method {
//    public static Scanner terminalinput = new Scanner(System.in);
//    public static void ubahdatabuku() throws IOException {
//     File database = new File("database.txt");
//     File temporarydatabase = new File("temporartDB.txt");
//     FileReader fileinput = null;
//     BufferedReader bufferinput = null;
//     FileWriter fileoutput = null;
//     BufferedWriter bufferoutput = null;

//     try {
//         fileinput = new FileReader(database);
//         bufferinput = new BufferedReader(fileinput);
//         fileoutput = new FileWriter(temporarydatabase);
//         bufferoutput = new BufferedWriter(fileoutput);

//         // Tampilkan data
//         System.out.println("\nlist buku");
//         tampilkandata();

//         // Ambil input user
//         System.out.print("\nmasukan data nomor berapa yang ingin anda ubah = ");
//         int numUpdate = terminalinput.nextInt();
//         // terminalinput.nextLine(); // Membersihkan sisa newline

//         // Looping
//         String data;
//         int entrycount = 0;
        
//         while ((data = bufferinput.readLine()) != null) {
//             entrycount++;
//             StringTokenizer ST = new StringTokenizer(data, ",");

//             if (entrycount == numUpdate) {
//                 System.out.println("\ndata yang ingin anda ubah");
//                 System.out.println("==========================");

//                 String primaryKey = ST.nextToken();
//                 System.out.println("primary key = " + primaryKey);
//                 System.out.println("tahun       = " + ST.nextToken());
//                 System.out.println("penulis     = " + ST.nextToken());
//                 System.out.println("penerbit    = " + ST.nextToken());
//                 System.out.println("judul       = " + ST.nextToken());

//                 boolean inginUpdate = getyesorno("apakah anda ingin mengubah data ini? ");

//                 if (inginUpdate) {
//                     // Ambil input data baru dari user
//                     System.out.println("\nsilahkan masukan input data yang baru");
//                     terminalinput.nextLine();
//                     System.out.println("=========================================");
//                     System.out.print("silahkan masukan nama penulis  = ");
//                     String penulis = terminalinput.nextLine();
//                     System.out.print("silahkan masukan nama penerbit = ");
//                     String penerbit = terminalinput.nextLine();
//                     System.out.print("silahkan masukan judul         = ");
//                     String judul = terminalinput.nextLine();
//                     System.out.print("silahkan masukan tahun terbit  = ");
//                     String tahun = cektahun();

//                     String dataBaru = primaryKey + "," + tahun + "," + penulis + "," + penerbit + "," + judul;
                    
//                     bufferoutput.write(dataBaru);
//                     bufferoutput.newLine();
//                 } else {
//                     bufferoutput.write(data);
//                     bufferoutput.newLine();
//                 }
//             } else {
//                 bufferoutput.write(data);
//                 bufferoutput.newLine();
//             }
//         }
//         bufferoutput.flush();

//     } finally {
//         if (bufferinput != null) bufferinput.close();
//         if (fileinput != null) fileinput.close();
//         if (bufferoutput != null) bufferoutput.close();
//         if (fileoutput != null) fileoutput.close();
//     }
    
//     // rename
//     database.delete();

//     temporarydatabase.renameTo(database);

//     System.out.println("\nData berhasil diubah.");
// }

//     public static void delatebuku() throws IOException {
//         // ambil database original
//         File database = new File("database.txt");
//         FileReader fileinput = null;
//         BufferedReader bufferinput = null;

//         // buat database sementara
//         File temporarydatabase = new File("temporartDB.txt");
//         FileWriter fileoutput = null;
//         BufferedWriter bufferoutput = null;

//         try {
//             fileinput = new FileReader(database);
//             bufferinput = new BufferedReader(fileinput);
//             fileoutput = new FileWriter(temporarydatabase);
//             bufferoutput = new BufferedWriter(fileoutput);
//         // tampilkan data
//         System.out.println("list buku");
//         try {
//             tampilkandata();
//         } catch (Exception e) {
//             System.err.println("data belum ada, silahkan tambah");
//         }

//         // ambil user input untuk memilih data yang akan di hapus
//         System.out.print("masukan data nomor berapa yang ingin anda hapus = ");
//         int numdelate = terminalinput.nextInt();

//         // looping untuk membaca data tiap baris
//         int entrycount = 0;

//         String data = bufferinput.readLine();

//         while (data != null) {
//             entrycount++;
//             boolean isdelate = false;
//             StringTokenizer ST = new StringTokenizer(data, ",");

//             // tampilkan data yang ingin di hapus
//             if (entrycount == numdelate) {
//                 System.out.println("data yang ingin anda hapus");
//                 System.out.println("==========================");
//                 System.out.println("primary key = " + ST.nextToken());
//                 System.out.println("tahun       = " + ST.nextToken());
//                 System.out.println("penulis     = " + ST.nextToken());
//                 System.out.println("penerbit    = " + ST.nextToken());
//                 System.out.println("judul       = " + ST.nextToken());
//                 isdelate = getyesorno("apakah anda yakin data ini sesuai? ");
//             }

//             if (isdelate) {
//                 System.out.println("data anda berhasil dihapus");
//             } else {
//                 bufferoutput.write(data);
//                 bufferoutput.newLine();
//             }
//             data = bufferinput.readLine();
//         }
//         bufferoutput.flush();
//     } finally {
//         if (fileinput!=null) fileinput.close();
//         if (bufferinput!=null) bufferinput.close();
//         if (fileoutput!=null) fileoutput.close();
//         if (bufferoutput!=null) bufferoutput.close();
//     }
//      // Cek apakah file lama ada
//      database.delete();
//      temporarydatabase.renameTo(database);
// }

//     public static void caridata() throws IOException {

//         // cek database ada atau tidak
//         try {
//             File file = new File("database.txt");
//         } catch (Exception e) {
//             System.err.println("data tidak tersedia");
//             System.err.println("silahkan tambah data");
//             return;
//         }

//         // ambil keyword dari user
//         System.out.print("masukan keyword anda = ");
//         String caristr = terminalinput.next();

//         String[] keyword = caristr.split("\\s+");

//         // cek keyword di dataase
//         cekbukudidatabase(keyword, true);

//     }

//     public static boolean cekbukudidatabase(String[] keywords, boolean isdisplay) throws IOException {
//         FileReader fileinput = null;
//         BufferedReader bufferedreader = null;
//         boolean isexist = false;

//         try {
//             fileinput = new FileReader("database.txt");
//             bufferedreader = new BufferedReader(fileinput);

//             String data = bufferedreader.readLine();
//             int jumlahdata = 0;

//             while (data != null) {
//                 // cek keyword dalam baris
//                 isexist = true;

//                 for (String keyword : keywords) {
//                     isexist = isexist && data.toLowerCase().contains(keyword.toLowerCase());
//                 }

//                 if (isexist) {
//                     if (isdisplay) {
//                         jumlahdata++;
//                         StringTokenizer stringtoken = new StringTokenizer(data, ",");
//                         stringtoken.nextToken();
//                         System.out.printf("| %d  |", jumlahdata);
//                         System.out.printf("\t%4s  ", stringtoken.nextToken());
//                         System.out.printf("|\t%-20s   ", stringtoken.nextToken());
//                         System.out.printf("|\t%-20s   ", stringtoken.nextToken());
//                         System.out.printf("|\t%s   ", stringtoken.nextToken());
//                         System.out.println("\n");
//                     } else {
//                         break;
//                     }
//                 }

//                 data = bufferedreader.readLine();
//             }
//         } finally {
//             if (bufferedreader != null) {
//                 bufferedreader.close();
//             }
//             if (fileinput != null) {
//                 fileinput.close();
//             }
//         }

//         return isexist;
//     }

//     public static void tambahdata() throws IOException {
//         FileWriter inputuser = null;
//         BufferedWriter bufferwriter = null;

//         try{
//             inputuser = new FileWriter("database.txt", true);
//             bufferwriter = new BufferedWriter(inputuser);
//         // mengambil input dari user
//         String penulis, tahun, penerbit, judul;

//         penulis = terminalinput.nextLine();
//         System.out.print("silahkan masukan nama penulis  = ");
//         penulis = terminalinput.nextLine();
//         System.out.print("silahkan masukan nama penerbit = ");
//         penerbit = terminalinput.nextLine();
//         System.out.print("silahkan masukan judul         = ");
//         judul = terminalinput.nextLine();
//         System.out.print("silahkan masukan tahun terbit  = ");
//         tahun = cektahun();

//         // cek buku di database
//         String[] keyword = { tahun + "," + penulis + "," + penerbit + "," + judul };

//         boolean isexist = cekbukudidatabase(keyword, false);

//         if (!isexist) {
//             long noentry = ambilnoentry(penulis, tahun) + 1;
//             String namatanpaspasi = penulis.replaceAll("\\s+", "");
//             String primarykey = namatanpaspasi + "_" + tahun + "_" + noentry;
//             System.out.println("\n------------data anda sebagai berikut------------");
//             System.out.println("-------------------------------------------------");
//             System.out.println("primary key    = " + primarykey);
//             System.out.println("tahun          = " + tahun);
//             System.out.println("nama penulis   = " + penulis);
//             System.out.println("nama penerbit  = " + penerbit);
//             System.out.println("judul buku     = " + judul);

//             boolean istambah = getyesorno("apakah anda ingin menambahkan data ini?");

//             if (istambah) {
//                 bufferwriter.newLine();
//                 bufferwriter.write(primarykey + "," + tahun + "," + penulis + "," + penerbit + "," + judul);
//                 bufferwriter.flush();
//             }
//         } else {
//             System.out.println("\n-----------------------------------");
//             System.out.println("data buku yang anda input sudah ada");
//             System.out.println("-----------------------------------");
//             cekbukudidatabase(keyword, true);
//         }
//     } finally{

//         if (inputuser!=null) {
//             inputuser.close();
//         }
//         if (bufferwriter!=null) {
//             bufferwriter.close();
//         }
//     }

//     }

//     public static long ambilnoentry(String penulis, String tahun) throws IOException {
//         FileReader fileReader = null;
//         BufferedReader bufferinput = null;
//         long entry = 0;

//         try {
//             fileReader = new FileReader("database.txt");
//             bufferinput = new BufferedReader(fileReader);
//             String data = bufferinput.readLine();
//             Scanner dataScanner;
//             String primarykey;

//             while (data != null) {
//                 dataScanner = new Scanner(data);
//                 dataScanner.useDelimiter(",");
//                 primarykey = dataScanner.next();
//                 dataScanner = new Scanner(primarykey);
//                 dataScanner.useDelimiter("_");

//                 penulis = penulis.replaceAll("\\s+", "");

//                 if (penulis.equalsIgnoreCase(dataScanner.next()) && tahun.equalsIgnoreCase(dataScanner.next())) {
//                     entry = dataScanner.nextInt();
//                 }
//                 data = bufferinput.readLine();
//             }
//         } finally {
//             // 3. Blok 'finally' akan selalu dieksekusi untuk menutup file
//             if (bufferinput != null) {
//                 bufferinput.close();
//             }
//             if (fileReader != null) {
//                 fileReader.close();
//             }
//         }

//         // Perintah return tetap di paling akhir
//         return entry;
//     }

//     public static String cektahun() throws IOException {

//         Scanner p = new Scanner(System.in);
//         String tahun1 = p.nextLine();
//         boolean tahunvalid = false;
//         while (!tahunvalid) {
//             try {
//                 Year.parse(tahun1);
//                 tahunvalid = true;
//             } catch (Exception e) {
//                 System.err.println("tahunnya salah");
//                 System.out.print("silahkan masukan tahun terbit lagi = ");
//                 tahun1 = p.nextLine();
//             }
//         }
//         return tahun1;
//     }

//     public static void tampilkandata() throws IOException {

//         // Menggunakan try-with-resources untuk memastikan file otomatis ditutup
//         try (BufferedReader bufferReader = new BufferedReader(new FileReader("database.txt"))) {

//             System.out.println(
//                     "\n| No |\tPrimary Key          |\tTahun |\tPenulis                |\tPenerbit               |\tJudul Buku");
//             System.out.println(
//                     "--------------------------------------------------------------------------------------------------------------------------");

//             String data;
//             int jumlahdata = 1;

//             // Loop akan berjalan selama masih ada baris yang bisa dibaca
//             while ((data = bufferReader.readLine()) != null) {
//                 StringTokenizer stringtoken = new StringTokenizer(data, ",");

//                 // Menggabungkan beberapa printf menjadi satu agar lebih rapi
//                 // Dan memastikan semua token/data ditampilkan
//                 System.out.printf("| %2d |\t%-20s |\t%4s  |\t%-20s   |\t%-20s   |\t%s%n",
//                         jumlahdata,
//                         stringtoken.nextToken(), // Menampilkan Primary Key
//                         stringtoken.nextToken(), // Tahun
//                         stringtoken.nextToken(), // Penulis
//                         stringtoken.nextToken(), // Penerbit
//                         stringtoken.nextToken() // Judul
//                 );
//                 jumlahdata++;
//             }

//             System.out.println(                "--------------------------------------------------------------------------------------------------------------------------");

//         } catch (FileNotFoundException e) {
//             System.err.println("\nDatabase tidak ditemukan");
//             System.err.println("Silahkan tambah data terlebih dahulu");
//             // Tidak perlu return, method akan selesai secara alami
//         }
//         // Tidak perlu .close() di sini, sudah diurus oleh try-with-resources
//     }

//     public static boolean getyesorno(String message) {
//         System.out.print("\n" + message + " (y/n) = ");
//         String pilihanuser = terminalinput.next();

//         while (!pilihanuser.equalsIgnoreCase("y") && !pilihanuser.equalsIgnoreCase("n")) {
//             System.err.println("pilihan anda ga valid, pilih y/n");
//             System.out.print("\n" + message + " (y/n) = ");
//             pilihanuser = terminalinput.next();
//         }
//         return pilihanuser.equalsIgnoreCase("y");
//     }

//     public static void clearscreen() {
// }
// }