package base;
import java.io.*;
import java.util.*;


/**
 * KIROLARIEN KUDEAKETA - Euskal azterketa eredua
 *
 * Helburua:
 * Kirolari profesionalen datuak kudeatzeko Java programa bat.
 * Fitxategitik datuak irakurri, menu bidez hainbat aukera eskaini
 * eta erabiltzailearen aukeren arabera emaitzak erakutsi.
 *
 * Fitxategia: KirolarienDatuak.csv (banatzaile: ';')
 * Aldaketa
 *
 */

public class KirolarienKudeaketa {

    // Arrayak hasieran null, gero dimentsionatuko ditugu kopuruaren arabera
    static String[] izenak;
    static String[] herrialdeak;
    static String[] kirolak;
    static double[] irabaziak;
    static int[] adinak;
    static double[] puntuazioak;
    static int[] lesioak;
    static int[] tituluak;
    static int kopurua = 0;
    
    static final String FICHEROIrakurri = "D:\\Zornotza 25-26\\Program\\Fitxategiak\\KirolarienDatuak.csv";  // Irakurketa Fitxategiaren izena
    static final String FICHEROIdatzi = "D:\\Zornotza 25-26\\Program\\Fitxategiak\\KirolarienDatuakLorea.txt";  // Irakurketa Fitxategiaren izena

    static Scanner sc = new Scanner(System.in, "UTF-8");

    public static void main(String[] args) {
    	   // Hasieran datuak fitxategitik kargatu eta erakutsi
    	datuakKargatu();
    	erakutsiDatuak();

        int aukera;
        do {
            aukera = menuaErakutsi();
            switch (aukera) {
                case 1:
                    kirolarenAraberaBistaratu();
                    break;
                case 2:
                    urtekoIrabazienBatezbestekoa();
                    break;
                case 3:
                    puntuazioAzpikoak();
                    break;
                case 4:
                    datuakAldatu();
                    break;
                case 5:
                    fitxategianGorde();
                    break;
                case 6:
                    tituluGehienGutxien();
                    break;
                case 7:
                    lesioGehieneko3();
                    break;
                case 8:
                    System.out.println("Programa amaitu da.");
                    break;
                default:
                    System.out.println("Errorea: Sartutako aukera ez da existitzen.");
            }
        } while (aukera != 8);
    }

   

    // ==============================================================
    // DATUAK KARGATU: kontatu -> sortu arrayak -> irakurri eta bistartu
    // ==============================================================

   public static void datuakKargatu() {
    try (Scanner irakurle = new Scanner(new File(FICHEROIrakurri))) {
        if (irakurle.hasNextLine()) irakurle.nextLine(); // Goiburua saltatu

        // Lehen buelta: zenbat kirolari dauden kontatu
        int kont = 0;
        while (irakurle.hasNextLine()) {
            irakurle.nextLine();
            kont++;
        }

        // Arrayak sortu zenbatuaren arabera
        izenak = new String[kont];
        herrialdeak = new String[kont];
        kirolak = new String[kont];
        irabaziak = new double[kont];
        adinak = new int[kont];
        puntuazioak = new double[kont];
        lesioak = new int[kont];
        tituluak = new int[kont];
        kopurua = kont;

    } catch (FileNotFoundException e) {
        System.out.println("Errorea: " + FICHEROIrakurri + " fitxategia ez da aurkitu.");
        System.exit(1);
    }

    // Bigarren buelta: datuak benetan kargatu
    try (Scanner irakurle = new Scanner(new File(FICHEROIrakurri))) {
        if (irakurle.hasNextLine()) irakurle.nextLine(); // Goiburua berriro saltatu
        int i = 0;
        while (irakurle.hasNextLine() && i < kopurua) {
            String lerroa = irakurle.nextLine();
            String[] zat = lerroa.split(";");

            if (zat.length == 8) {
                izenak[i] = zat[0].trim();
                herrialdeak[i] = zat[1].trim();
                kirolak[i] = zat[2].trim();
                irabaziak[i] = Double.parseDouble(zat[3].trim());
                adinak[i] = Integer.parseInt(zat[4].trim());
                puntuazioak[i] = Double.parseDouble(zat[5].trim());
                lesioak[i] = Integer.parseInt(zat[6].trim());
                tituluak[i] = Integer.parseInt(zat[7].trim());
                i++;
            }
        }

        //System.out.println("Datuak ondo kargatu dira (" + kopurua + " kirolari).");

    } catch (Exception e) {
        System.out.println("Errorea fitxategia irakurtzean.");
    }
}

// ==================== 1.B - DATUAK ERAKUTSI ====================
public static void erakutsiDatuak() {
    System.out.println("\n===== KIROLARIEN ZERRENDA =====");
    System.out.println("Izena | Herrialdea | Kirola | Irabaziak | Adina | Puntuazioa | Lesioak | Tituluak");
    System.out.println("-------------------------------------------------------------------------------");

    for (int i = 0; i < kopurua; i++) {
        System.out.println(
            izenak[i] + " | " +
            herrialdeak[i] + " | " +
            kirolak[i] + " | " +
            irabaziak[i] + " | " +
            adinak[i] + " | " +
            puntuazioak[i] + " | " +
            lesioak[i] + " | " +
            tituluak[i]
        );
    }

    System.out.println("\nGuztira: " + kopurua + " kirolari.");
}
    // ==============================================================
    // MENUA erakutsi
    // ==============================================================
    public static int menuaErakutsi() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Kirolaren arabera bistaratzea");
        System.out.println("2. Urteko irabazien batezbestekoa");
        System.out.println("3. Batezbestekoa baino puntuazio txikiagoa edo berdina duten kirolariak");
        System.out.println("4. Kirolari baten datuak aldatzea");
        System.out.println("5. Datuak fitxategian gordetzea");
        System.out.println("6. Titulu gehien eta gutxien dituen kirolariak");
        System.out.println("7. Lesio gehien dituzten 3 kirolariak");
        System.out.println("8. Irten");
        System.out.print("Aukeratu aukera: ");

        int aukera = -1;
        try {
            aukera = sc.nextInt();
        } catch (InputMismatchException e) {
            sc.nextLine(); // gaizki sartutakoa kendu
            aukera = -1;
        }
        return aukera;
    }

    // ==============================================================
    // 1. Kirolaren arabera bistaratzea
    // ==============================================================
    public static void kirolarenAraberaBistaratu() {
        sc.nextLine();
        System.out.print("Sartu kirolaren izena: ");
        String s = sc.nextLine().trim();
        boolean aurkitua = false;

        for (int i = 0; i < kopurua; i++) {
            if (izenak[i].equalsIgnoreCase(s)) {
                if (!aurkitua) {
                    System.out.println("Izena | Herrialdea | UrtekoIrabaziak | Adina | Puntuazioa | Lesioak | Tituluak");
                    System.out.println("-----------------------------------------------------------------");
                }
                System.out.println(
                    izenak[i] + " | " +
                    herrialdeak[i] + " | " +
                    String.format("%.2f", irabaziak[i]) + " | " +
                    adinak[i] + " | " +
                    String.format("%.2f", puntuazioak[i]) + " | " +
                    lesioak[i] + " | " +
                    tituluak[i]
                );
                aurkitua = true;
            }
        }
        if (!aurkitua) System.out.println("Errorea: Sartutako kirola ez da existitzen.");
    }

    // ==============================================================
    // 2. Urteko irabazien batezbestekoa
    // ==============================================================
    public static void urtekoIrabazienBatezbestekoa() {
        if (kopurua == 0) { System.out.println("Ez da daturik kargatuta."); return; }
        double suma = 0.0;
        for (int i = 0; i < kopurua; i++) suma += irabaziak[i];
        double batez = suma / kopurua;
        System.out.println("Kirolarien batezbesteko irabaziak: " + String.format("%.2f", batez) + " €.");
    }

    // ==============================================================
    // 3. Puntuazioaren batezbestekoa eta azpikoak erakutsi
    // ==============================================================
    public static void puntuazioAzpikoak() {
        if (kopurua == 0) { System.out.println("Ez da daturik kargatuta."); return; }
        double suma = 0.0;
        for (int i = 0; i < kopurua; i++) suma += puntuazioak[i];
        double batez = suma / kopurua;
        System.out.println("Puntuazioaren batezbestekoa: " + String.format("%.2f", batez));

        List<String> azpikoak = new ArrayList<>();
        for (int i = 0; i < kopurua; i++) {
            if (puntuazioak[i] <= batez) azpikoak.add(izenak[i]);
        }

        if (azpikoak.isEmpty()) {
            System.out.println("Ez dago batezbestekoaren azpitik edo berdinak diren kirolarik.");
        } else {
            System.out.print("Batezbestekoaren azpitik dauden kirolariak: ");
            for (int i = 0; i < azpikoak.size(); i++) {
                System.out.print(azpikoak.get(i));
                if (i < azpikoak.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }
    

    // ==============================================================
    // 4. Kirolari baten datuak aldatzea
    // ==============================================================
    public static void datuakAldatu() {
        sc.nextLine();
        System.out.print("Sartu kirolariaren izena: ");
        String s = sc.nextLine().trim();
        boolean aurkitua = false;

        for (int i = 0; i < kopurua; i++) {
            if (izenak[i].equalsIgnoreCase(s)) {
                aurkitua = true;
                try {
                    System.out.print("Urteko irabazi berriak (positibo): ");
                    double irab = sc.nextDouble();
                    System.out.print("Puntuazio berria (0-10): ");
                    double punt = sc.nextDouble();
                    System.out.print("Lesio kopurua (>=0): ");
                    int les = sc.nextInt();
                    System.out.print("Titulu kopurua (>=0): ");
                    int tit = sc.nextInt();
                    sc.nextLine();

                    if (irab <= 0 || punt < 0 || punt > 10 || les < 0 || tit < 0) {
                        System.out.println("Errorea: Sartutako balioa ez da zuzena.");
                    } else {
                        irabaziak[i] = irab;
                        puntuazioak[i] = punt;
                        lesioak[i] = les;
                        tituluak[i] = tit;
                        System.out.println("Datuak ongi eguneratu dira.");
                    }
                } catch (InputMismatchException e) {
                    sc.nextLine();
                    System.out.println("Errorea: Sartutako balioa ez da zuzena.");
                }
                break;
            }
        }
        if (!aurkitua) System.out.println("Errorea: Kirolaria ez da aurkitu.");
    }

    // ==============================================================
    // 5. Datuak fitxategian gordetzea (besteko izenarekin)
    // ==============================================================
    public static void fitxategianGorde() {
        if (kopurua == 0) { System.out.println("Ez da daturik gorde ahal."); return; }
        String outName = "KirolarienDatuak_out.csv";
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(outName), "UTF-8"))) {
            pw.println("Izena;Herrialdea;Kirola;UrtekoIrabaziak;Adina;Puntuazioa;Lesioak;Tituluak");
            for (int i = 0; i < kopurua; i++) {
                pw.println(
                    izenak[i] + ";" +
                    herrialdeak[i] + ";" +
                    kirolak[i] + ";" +
                    String.format(Locale.US, "%.2f", irabaziak[i]) + ";" +
                    adinak[i] + ";" +
                    String.format(Locale.US, "%.2f", puntuazioak[i]) + ";" +
                    lesioak[i] + ";" +
                    tituluak[i]
                );
            }
            System.out.println("Datuak ondo gorde dira fitxategian.");
        } catch (IOException e) {
            System.out.println("Errorea: datuak ez dira gorde fitxategian.");
        }
    }

    // ==============================================================
    // 6. Titulu gehien eta gutxien dituzten kirolariak eta aldea
    // ==============================================================
    public static void tituluGehienGutxien() {
        if (kopurua == 0) { System.out.println("Ez da daturik kargatuta."); return; }
        int iMax = 0, iMin = 0;
        for (int i = 1; i < kopurua; i++) {
            if (tituluak[i] > tituluak[iMax]) iMax = i;
            if (tituluak[i] < tituluak[iMin]) iMin = i;
        }
        int max = tituluak[iMax];
        int min = tituluak[iMin];
        System.out.println("Kirolari arrakastatsuena: " + izenak[iMax] + ", " + max + " titulu ditu");
        System.out.println("Titulu gutxien duen Kirolaria: " + izenak[iMin] + " da eta " + min + " titulu ditu");
        System.out.println("Bien arteko aldea: " + (max - min) + " titulu dira");
    }

    // ==============================================================
    // 7. Lesio gehien dituzten 3 kirolariak (berdinketan adina txikiena lehenetsi)
    // ==============================================================
    public static void lesioGehieneko3() {
        if (kopurua == 0) { System.out.println("Ez da daturik kargatuta."); return; }

        Integer[] idx = new Integer[kopurua];
        for (int i = 0; i < kopurua; i++) idx[i] = i;

        Arrays.sort(idx, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                int cmp = Integer.compare(lesioak[b], lesioak[a]); // jaitsi
                if (cmp != 0) return cmp;
                return Integer.compare(adinak[a], adinak[b]); // berdinketan adina txikiena lehen
            }
        });

        System.out.println("Lesio gehien dituzten 3 kirolariak:");
        for (int k = 0; k < Math.min(3, kopurua); k++) {
            int i = idx[k];
            System.out.println((k + 1) + ". " + izenak[i] + " - " + lesioak[i] + " lesio (Adina: " + adinak[i] + ")");
        }
    }
}