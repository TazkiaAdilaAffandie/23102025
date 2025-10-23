public class BelajarArray {
    public static void main(String[] args) {
         String namaSiswaXR8[]={"Shabrina "," Tazkia ","Alsa ","Faliha"};
         String[] eskul={"Graphic Design, IT Software, Theatre"};
         String alamat[]={"Banyuwangi, Dubai, Bandung, Jakarta"};
        char jenisKelamin[]= new char[2];
        jenisKelamin[0]='P';
        jenisKelamin[1]='L';

        System.out.println(jenisKelamin[0]);
        System.out.println(jenisKelamin[1]);

        System.out.println("List students of XR8");
        for (int i = 0; i < namaSiswaXR8.length; i++) {
            System.out.println(namaSiswaXR8[i]);
        }

        String NamaKota[]={"Malang","Surabaya","Jember","Jakarta","Sidoarjo"};
        System.out.println("List nama kota");
        System.out.println("====================");
        for (int i = 0; i < NamaKota.length; i++) {
            System.out.println("- " + NamaKota[i]);
        }

        String MataPelajaran[]={"Matematika","Agama","Seni budaya","Sejarah","RPL","Bahasa Inggris"};
        System.out.println("List mata pelajaran");
        System.out.println("====================");
        for (int i = 0; i < MataPelajaran.length; i++) {
            System.out.println((i+1)+". " +MataPelajaran[i]);
        }

        String NamaHewan[]={"Dog","Cat","rabbit","Hamster","Guenie pig"};
        System.out.println("List nama hewan yang panjang hurufnya lebih dari 4 karakter");
        System.out.println("===================");
        for (int i = 0; i < NamaHewan.length; i++) {
            if(NamaHewan[i].length()>4)
            System.out.println("- "+ NamaHewan[i]);
            
        }



    }
}

