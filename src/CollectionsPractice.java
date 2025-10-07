import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        int[] arr = new int[3];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;

        ArrayList<Integer> arrList = new ArrayList<>();
        arrList.add(1);
        arrList.add(2);
        arrList.add(3);
        arrList.add(4);
        arrList.add(5);

        System.out.println("Panjang array: " + arr.length);
        System.out.println("Ukuran ArrayList: " + arrList.size());

        System.out.println("\n=== GENERICS DASAR ===");

        ArrayList rawList = new ArrayList();
        rawList.add("Teks");
        rawList.add(123);
        rawList.add(45.6);

        ArrayList<String> listString = new ArrayList<>();
        listString.add("Satu");
        listString.add("Dua");

        ArrayList<Double> listDouble = new ArrayList<>();
        listDouble.add(3.14);
        listDouble.add(2.71);

        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Andi");
        daftarMahasiswa.add("Budi");
        daftarMahasiswa.add("Cici");
        daftarMahasiswa.add("Dedi");
        daftarMahasiswa.add("Eka");
        daftarMahasiswa.add(2, "Fani");
        System.out.println(daftarMahasiswa);

        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));
        System.out.println("Apakah ada Budi? " + daftarMahasiswa.contains("Budi"));
        System.out.println("Index Cici: " + daftarMahasiswa.indexOf("Cici"));
        System.out.println("Ukuran: " + daftarMahasiswa.size());

        daftarMahasiswa.set(1, "Bobby");
        System.out.println("Setelah update: " + daftarMahasiswa);

        daftarMahasiswa.remove(0);
        daftarMahasiswa.remove("Eka");
        System.out.println("Setelah remove: " + daftarMahasiswa);
        daftarMahasiswa.clear();
        System.out.println("Kosong? " + daftarMahasiswa.isEmpty());

        System.out.println("\n=== ITERASI ARRAYLIST ===");

        ArrayList<Integer> angka = new ArrayList<>();
        angka.add(10);
        angka.add(20);
        angka.add(30);
        angka.add(40);
        angka.add(50);

        for (int i = 0; i < angka.size(); i++) System.out.println("For: " + angka.get(i));
        for (int n : angka) System.out.println("For-each: " + n);
        int i = 0;
        while (i < angka.size()) {
            System.out.println("While: " + angka.get(i));
            i++;
        }
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) System.out.println("Iterator: " + it.next());

        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");

        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Andi", "123", "TI"});
        dataMahasiswa.add(new String[]{"Budi", "124", "SI"});
        dataMahasiswa.add(new String[]{"Cici", "125", "MI"});
        for (String[] mhs : dataMahasiswa)
            System.out.printf("%-10s %-10s %-10s%n", mhs[0], mhs[1], mhs[2]);

        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);
        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);
        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);
        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);
        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
        numbers.add(25);
        System.out.println("Frekuensi 25: " + Collections.frequency(numbers, 25));

        System.out.println("\n=== SEARCHING DAN SORTING ===");

        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");
        Collections.sort(buah);
        System.out.println("Sorted buah: " + buah);
        int idx = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary search Mangga: " + idx);
        System.out.println("Linear search Pisang: " + linearSearch(buah, "Pisang"));

        System.out.println("\n=== ARRAYLIST 2D ===");

        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        ArrayList<Integer> row1 = new ArrayList<>();
        Collections.addAll(row1, 1, 2, 3);
        ArrayList<Integer> row2 = new ArrayList<>();
        Collections.addAll(row2, 4, 5);
        ArrayList<Integer> row3 = new ArrayList<>();
        Collections.addAll(row3, 6, 7, 8, 9);
        matrix2D.add(row1);
        matrix2D.add(row2);
        matrix2D.add(row3);
        printMatrix2D(matrix2D);

        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Java", "Author A", "2020", "tersedia"});
        daftarBuku.add(new String[]{"Python", "Author B", "2021", "tersedia"});
        daftarBuku.add(new String[]{"C++", "Author C", "2019", "dipinjam"});
        daftarBuku.add(new String[]{"C#", "Author D", "2022", "tersedia"});
        daftarBuku.add(new String[]{"PHP", "Author E", "2018", "tersedia"});

        pinjamBuku(daftarBuku, "Java");
        kembalikanBuku(daftarBuku, "C++");
        String[] buku = cariBuku(daftarBuku, "Python");
        if (buku != null) System.out.println("Ditemukan: " + buku[0] + " - " + buku[3]);

        System.out.println("Buku tersedia:");
        for (String[] bk : daftarBuku)
            if (bk[3].equals("tersedia")) System.out.println(bk[0]);

        System.out.println("\n=== PERFORMANCE COMPARISON ===");
        int[] arrayPerf = new int[1000000];
        ArrayList<Integer> listPerf = new ArrayList<>();
        long start = System.nanoTime();
        int val = arrayPerf[500000];
        long end = System.nanoTime();
        System.out.println("Array access: " + (end - start) + " ns");
        for (int j = 0; j < 1000000; j++) listPerf.add(j);
        start = System.nanoTime();
        int val2 = listPerf.get(500000);
        end = System.nanoTime();
        System.out.println("ArrayList access: " + (end - start) + " ns");
    }

    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println(title + ": " + list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).equals(target)) return i;
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equals(judul) && buku[3].equals("tersedia")) {
                buku[3] = "dipinjam";
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equals(judul) && buku[3].equals("dipinjam")) {
                buku[3] = "tersedia";
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku)
            if (buku[0].equals(judul)) return buku;
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) return 0.0;
        double sum = 0;
        for (int v : values) sum += v;
        return sum / values.size();
    }
}
