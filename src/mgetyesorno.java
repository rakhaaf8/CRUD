
public class mgetyesorno {
  public static boolean getyesorno(String message) {
        System.out.print("\n" + message + " (y/n) = ");
        String pilihanuser = configscanner.terminalInput.next();
        configscanner.terminalInput.nextLine();

        while (!pilihanuser.equalsIgnoreCase("y") && !pilihanuser.equalsIgnoreCase("n")) {
            System.err.println("pilihan anda ga valid, pilih y/n");
            System.out.print("\n" + message + " (y/n) = ");
            pilihanuser = configscanner.terminalInput.next();
            configscanner.terminalInput.nextLine();
        }
        return pilihanuser.equalsIgnoreCase("y");
    }
}
