/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SearchingLab;
//class SearchingLab berada di package SearchingLab
import java.util.Arrays;
//memanggil class Arrays
//@author Richard
    public class SearchingLab2{ //Awal dari class SearchingLab

        static int linearSearch(int[] data, int target) {
            //method linearSearch dengan paramater array data dan parameter target
            int comparison = 0;
            //deklarasi dan inisialisasi nilai 0 untuk variabel comparison
            System.out.println("Data awal adalah " + Arrays.toString(data));
            for (int i = 0; i < data.length; i++) {
                //perulangan akan dilakukan selama i kurang dari panjang array data, lalu menambah nilai i pada setiap perulangan
                comparison++;
                //menambahkan variabel comparison sebesar 1 setiap perbandingan data
                if (data[i] == target) {
                    //jika data pada indeks array data ke-i sama dengan target maka,
                    System.out.println("Perbandingan yang dilakukan di linear search :" + comparison);
                    //menampilkan jumlah perbandingan yang dilakukan pada linear search
                    System.out.println();
                    //untuk membuat baris baru sebagai pemisah
                    return i;
                    //mengembalikan nilai i
                }
            }
            return -1;
            //mengemmbalikan nilai -1 jika tidak ada elemen yang cocok denggan elemen array yang terdapat pada array data
        }

        static int binarySearch(int[] data, int target) {
            //method binarySearch dengan paramater array data dan parameter target
            int comparison = 0;
            //deklarasi dan inisialisasi nilai 0 untuk variabel comparison
            int left = 0, right = data.length - 1;
            System.out.println("Data setelah di urut adalah " + Arrays.toString(data));
            while (left <= right) {
                int mid = left + (right - left) / 2;
                //rumus untuk menemukan nilai mid
                comparison++;
                //menambahkan variabel comparison sebesar 1 setiap perbandingan data
                if (data[mid] == target) {
                    //jika data pada indeks array data ke-mid sama dengan target maka,
                    System.out.println("Perbandingan yang dilakukan di binary search :" + comparison);
                    //menampilkan jumlah perbandingan yang dilakukan pada binary search
                    System.out.println();
                    //untuk membuat baris baru sebagai pemisah
                    return mid;
                    //mengembalikan nilai mid
                } else if (data[mid] < target) {
                    //jika tidak, jika data [ada indeks array data ke-mid kurang target maka,
                    left = mid + 1;
                    //menyimpan hasil mid + 1 di variabel left
                } else {
                    //jika tidak maka,
                    right = mid - 1;
                    //menyimpan hasil mid - 1 di variabel right
                }
            }//perulangan yang dilakukan untuk mencari target yang dimulai dari tengah panjang array
            return -1;
            //mengemmbalikan nilai -1 jika tidak ada elemen yang cocok denggan elemen array yang terdapat pada array data
        }

        static int interpolationSearch(int[] data, int target) {
            //method interpolationSearch dengan paramater array data dan parameter target
            int comparison = 0;
            //deklarasi dan inisialisasi nilai 0 untuk variabel comparison
            int low = 0, high = data.length - 1;
            System.out.println("Data setelah di urut adalah " + Arrays.toString(data));
            while (low <= high && target >= data[low] && target <= data[high]) {
                comparison++;
                //menambahkan variabel comparison sebesar 1 setiap perbandingan data
                if (data[low] == data[high]) {
                    //jika data pada indeks array data ke-low sama dengan data pada indeks array data ke-high maka,
                    if (data[low] == target) {
                        //jikka data pada indeks array data ke-low sama dnegan target maka,
                        System.out.println("Perbandingan yang dilakukan di interpolation search :" + comparison);
                        //menampilkan jumlah perbandingan yang dilakukan pada interpolation search
                        System.out.println();
                        //untuk membuat baris baru sebagai pemisah
                        return low;
                        //mengembalikan nilai low
                    } else {
                        //jika tidak maka,
                        return -1;
                        //mengembalikan nilai -1
                    }
                }
                int pos = low + (int) (((long) (target - data[low]) * (high - low)) / (data[high] - data[low]));
                //rumus yang digunakan untuk mencari pos
                if (data[pos] == target) {
                    //jika data pada indeks array data ke-pos sama dengan target maka,
                    System.out.println("Perbandingan yang dilakukan di interpolation search :" + comparison);
                    //menampilkan jumlah perbandingan yang dilakukan pada interpolation search
                    System.out.println();
                    //untuk membuat baris baru sebagai pemisah
                    return pos;
                    //mengembalikan nilai pos
                } else if (data[pos] < target) {
                    //jika tidak,jika data pada indeks array data ke-pos kurang dari target maka,
                    low = pos + 1;
                    //menyimpan hasil pos + 1 di variabel low
                } else {
                    //jika tidak maka
                    high = pos - 1;
                    //menyimpan hasil pos - 1 di variabel high
                }
            }//perulangan yang dilakukan untuk mencari target yang dimulai dari tengah panjang array
            return -1;
            //mengemmbalikan nilai -1 jika tidak ada elemen yang cocok denggan elemen array yang terdapat pada array data
        }

        static void printHasil(int[] data, int[] target) {
            for (int i = 0; i < target.length; i++) {
                int targetDicari = target[i];
                System.out.println("Target : "+target[i]);
                int result1 = linearSearch(data, targetDicari);
                //deklarasi variabel integer result1 dengam memanggil method linearSearch dengan parameter data dan target
                //memanggil method dataUrut dengan parameter data, untuk menguurutkan array secara ascending
                int result2 = binarySearch(data, targetDicari);
                //deklarasi variabel integer result2 dengam memanggil method linearSearch dengan parameter data dan target
                int result3 = interpolationSearch(data, targetDicari);
                //deklarasi variabel integer result3 dengam memanggil method linearSearch dengan parameter data dan target
                if (result1 != -1) {
                    //jika result1 tidak sama dengan -1 maka,
                    System.out.println("Elemen ketemu di index " + result1 + " menggunakan algoritma linear search");
                    //perintah ini akan menampilkan bahwa elemen ketemua di index result1 menggunakan algoritma linear search
                } else {
                    //jika tidak maka
                    System.out.println("Elemen tidak ketemu di array");
                    //perintah ini akan menampilkan bahwa tidak menemukan target yang dicari pada array data
                }
                if (result2 != -1) {
                    //jika result1 tidak sama dengan -1 maka,
                    System.out.println("Elemen ketemu di index " + result2 + " menggunakan algoritma binary search");
                    //perintah ini akan menampilkan bahwa elemen ketemua di index result2 menggunakan algoritma binary search
                } else {
                    //jika tidak maka
                    System.out.println("Elemen tidak ketemu di array");
                    //perintah ini akan menampilkan bahwa tidak menemukan target yang dicari pada array data
                }
                if (result3 != -1) {
                    //jika result1 tidak sama dengan -1 maka,
                    System.out.println("Elemen ketemu di index " + result3 + " menggunakan algoritma interpolation search");
                    //perintah ini akan menampilkan bahwa elemen ketemua di index result3 menggunakan algoritma interpolation search
                } else {
                    //jika tidak maka
                    System.out.println("Elemen tidak ketemu di array");
                    //perintah ini akan menampilkan bahwa tidak menemukan target yang dicari pada array data
                }
                System.out.println();
            }
        }
        public static void main(String[] args) {
        int[] dataA = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] targetA = {20, 60, 100};
        System.out.println("Data A");
        printHasil(dataA, targetA);
        int[] dataB = {1, 2, 3, 4, 5, 6, 7, 8, 9, 1000};
        int[] targetB = {2, 5, 1000};
        System.out.println("Data B");
        printHasil(dataB, targetB);
        int[] dataC = new int[1000];
        //deklarasi dan memesan ruang array data sebanyak 1000
        for (int i = 0; i < dataC.length; i++) {
            dataC[i] = i + 1;
        }//mengisi elemen yang ada di array data setiap iterasi
        int[] targetC = {100, 500, 1000};
        System.out.println("Data C");
        printHasil(dataC, targetC);

    }//Akhir dari class SearchingLab
    }

    
