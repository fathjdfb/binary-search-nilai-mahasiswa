public class BinarySearchNilai {
     public static int binarySearch(int[] data, int key) {
        int low = 0;
        int high = data.length - 1;
        int langkah = 0;

        while (low <= high) {
            langkah++;
            int mid = (low + high) / 2;

            System.out.println("Langkah " + langkah +
                    ": low=" + low + ", high=" + high + ", mid=" + mid);

            if (data[mid] == key) {
                System.out.println("Jumlah langkah pencarian: " + langkah);
                return mid;
            } else if (key < data[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println("Jumlah langkah pencarian: " + langkah);
        return -1;
    }

    public static void main(String[] args) {

        // a. Menyimpan array nilai terurut
        int[] nilai = {55, 65, 70, 75, 80, 85, 90};
        int cari = 80;

        // b. Mencari nilai dengan Binary Search
        int hasil = binarySearch(nilai, cari);

        // c. Menampilkan hasil
        if (hasil != -1) {
            System.out.println("Nilai ditemukan");
            System.out.println("Indeks ditemukan: " + hasil);
        } else {
            System.out.println("Nilai tidak ditemukan");
        }
    }
}

