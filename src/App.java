public class App {
    public static void main(String[] args) throws Exception {
        String pilihanuser;
        Boolean booleaninput = true;

        while (booleaninput) {
            mclearscreen.clearScreen();
            System.out.println("---------------------------------");
            System.out.println("--selamat datang di program ini--");
            System.out.println("---------------------------------");
            System.out.println("\npilih opsi berikut = ");
            System.out.println("1. lihat seluruh buku");
            System.out.println("2. cari buku");
            System.out.println("3. tambah data buku");
            System.out.println("4. ubah data buku");
            System.out.println("5. hapus data buku");
            System.out.print("\nanda ingin memilih yang mana = ");
            pilihanuser = configscanner.terminalInput.next();

            switch (pilihanuser) {
                case "1":
                    System.out.println("\n======================");
                    System.out.println("LIST SELURUH DATA BUKU");
                    System.out.println("======================");
                    mtampilkandata.tampilkandata();
                    break;
                case "2":
                    System.out.println("\n==============");
                    System.out.println("CARI DATA BUKU");
                    System.out.println("==============");
                    mcaridata.caridata();
                    break;
                case "3":
                    System.out.println("\n================");
                    System.out.println("TAMBAH DATA BUKU");
                    System.out.println("================");
                    mtambahdata.tambahdata();
                    mtampilkandata.tampilkandata();
                    break;
                case "4":
                    System.out.println("\n==============");
                    System.out.println("UBAH DATA BUKU");
                    System.out.println("==============");
                    mubahdatabuku.ubahdatabuku();
                    break;
                case "5":
                    System.out.println("\n===============");
                    System.out.println("HAPUS DATA BUKU");
                    System.out.println("===============");
                    mdelatebuku.delatebuku();
                    break;
                default:
                    System.err.println("\ninput anda tidak sesuai, pilih 1-5");
            }
            booleaninput = mgetyesorno.getyesorno("apakah anda ingin lanjut?");
        }

    }
}

