package SearchingLab;
import java.util.Scanner;
public class SearchingLab{
    public static void main(String[] args){ /*method main, tempat tempat program pertama kali dijalankan, 
                                              yang berarti semua program dijalankan di dalam kurawal ini.*/
        Scanner input = new Scanner(System.in);  // objek dari scanner berjudul "input".
        int[] datasetA = {10, 20, 20, 20, 50, 60, 70, 80, 90, 100}; // deklarasi array dataA yang memiliki panjang 10 yang sudah terurut
        int[] datasetB = {1, 5, 5, 4, 5, 6, 7, 8, 9, 1000}; // deklarasi array dataB yang memiliki panjang 10 yang sudah terurut
        int[] datasetC = new int[1000]; // deklarasi array datasetC dengan panjang 1000, diisi lewat perulangan di bawah
        for (int i = 0; i < datasetC.length; i++) { /* perulangan for dengan i bernilai awal 0, i akan dilakukan hingga kurang dari datasetC.length,
                                                     i akan bertambah 1 setiap perulangan */
            datasetC[i] = (i+1); // datassetC indeks ke i akan di isi dengan i+1 
        } // kurawal penutup for
        
        datasetC[10]=50; // datasetC indeks ke 10 berisi nilai 50
        datasetC[11]=50; // datasetC indeks ke 11 berisi nilai 50
        
        prosesDataset("A", datasetA, input); //  memanggil metode prosesDataset berparameter tulisan A, datasetA, input
        prosesDataset("B", datasetB, input); //  memanggil metode prosesDataset berparameter tulisan B, datasetB, input
        prosesDataset("C", datasetC, input); //  memanggil metode prosesDataset berparameter tulisan C, datasetC, input
    } // kurawal penutup method main 
    
    static void prosesDataset(String namaDataset, int[] data, Scanner input){ // metode prosesDataset berisi parameter namaDataset, data, dan Scanner input
        int[] dataUrut = data.clone(); // deklarasi array dataUrut berinisialisasi salinan isi array data
        insertionSort(dataUrut); // memanggil metode insertionSort berparameter dataUrut
        
        System.out.println(namaDataset); // menampilkan isi variabel namaDataset
        System.out.println("Data awal adalah "); // menampilkan Data awal adalah
        tampilkanArray(data); // memanggil metode tampilkanArray dengan parameter data
        System.out.print("Masukkan nilai target yang dicari untuk "+namaDataset+" : "); // menampilkan Masukkan nilai target yang dicari untuk " (menampilkan namaDataset) :
        int target = input.nextInt(); // lalu input pengguna disimpan ke target dengan tipe data int
        
        System.out.print("Data " + namaDataset + " (awal) : "); // menampilkan data(menampilkan namaDataset) " (awal) :
        tampilkanArray(data); // memanggil metode tampilkanArray dengan parameter data
        int hasilLinear =  linearSearch(data, target); // deklarasi hasilLinear dengan inisialisasi metode linearSearch berparameter data dan target
        
        System.out.println(); // menampilkan baris kosong yang berfungsi memberi jarak enter 
        System.out.print("Data " + namaDataset + " (urut) : "); // menampilkan data(menampilkan namaDataset) " (urut) :
        tampilkanArray(dataUrut); // memanggil metode tampilkanArray dengan parameter dataUrut
        
        int hasilBinary = binarySearch(dataUrut, target); // deklarasi hasilBinary berinisialisasi metode binarySearch dengan parameter dataUrut dan target
        int hasilInterpolation = interpolationSearch(dataUrut, target); // deklarasi hasilInterpolation berinisialisasi interpolationSearch dengan parameter dataUrut dan target
        
        System.out.println(); // menampilkan baris kosong yang berfungsi memberi jarak enter 
        tampilkanHasilIndeks("Linear search", hasilLinear); // menampilkan tulisan Linear search beserta hasilnya
        tampilkanHasilIndeks("Binary search", hasilBinary); // menampilkan tulisan Binary search beserta hasilnya
        tampilkanHasilIndeks("Interpolation search", hasilInterpolation); // menampilkan tulisan Interpolation search beserta hasilnya
        System.out.println(); // menampilkan baris kosong yang berfungsi memberi jarak enter 
    } // kurawal penutup metode prosesDataset
    
    static void tampilkanHasilIndeks(String namaAlgoritma, int indeks) { // metode tampilkanHasilIndeks dengan parameter namaAlgoritma dan indeks
        if (indeks != -1) { // jika kondisi indeks tidak sama dengan -1
            System.out.println("Elemen ketemu di index " + indeks + " menggunakan " + namaAlgoritma); /* maka akan menampilkan tulisan Elemen ketemu di index " (tampil indeks) 
                                                                                                         menggunakan (tampil namaAlgoritma)*/
        } else { // jika kondisi if tidak terpenuhi
            System.out.println("Elemen tidak ditemukan (-1) menggunakan " + namaAlgoritma); /* aka akan menampilkan tulisan Elemen tidak ditemukan (-1) 
                                                                                               menggunakan (tampilkan namaAlgoritma) */
        } // kurawal penutup else
    } // kurawal penutup metode tampilkanHasilIndeks
    
    static void tampilkanSemuaIndeks(int hasil, String semua) { // metode tampilkanSemuaIndeks dengan parameter hasil dan nama
        if (hasil == -1) { // jika kondisi hasil sama dengan -1
            System.out.println("Semua indeks : -1"); // maka tampilkan tulisan semua indeks : -1
        } else { // kondisi sebelumnya tidak terpenuhi
            System.out.println("Semua indeks : " + semua); // tampilkan tulisan semua indeks : dan menampilkan hasilnya
        } // kurawal penutup else
    } // kurawal penutup metode tampilkanSemuaIndeks
    
    static void tampilkanArray (int[] data){ // metode tampilkanArray dengan parameter data
        System.out.print("["); // menampilkan kurung siku pembuka
        for (int i = 0; i < data.length; i++) { /* perulangan for dengan i bernilai awal 0, i akan dilakukan hingga kurang dari data.length,
                                                     i akan bertambah 1 setiap perulangan */
            System.out.print(data[i]); // menampilkan isi array data[i] 
            if (i < data.length -1){ // jika kondisi i kurang dari data.length-1
                System.out.print(", "); // maka akan menampilkan koma
            } // kurawal penutup if
        } System.out.println("]"); // menampilkan penutup kurung siku penutup
    } // kurawal penutup metode tampilkanArray
    
    
    static void insertionSort(int[] data){ // metode insertionSort berparameter array data
        for (int i = 1; i < data.length; i++) { /* perulangan for dengan i bernilai awal 1, i akan dilakukan hingga kurang dari data.length,
                                                     i akan bertambah 1 setiap perulangan */
            int key = data[i]; // deklarasi key berinisialisasi data[i]
            int j = i -1; // deklarasi j, inisialisasi i-1
            while (j >= 0 && data[j] > key){ // perulangan akan dilakukan selama j lebih dari atau  sama dengan 0 dan data[j] lebih dari key
                data[j+1] = data[j]; // data[j] disalin ke data[j+1] (digeser satu langkah ke kanan)
                j--; // j akan berkurang 1
            } // kurawal penutup while
            data[j+1] = key; // key disimpan menjadi data[j+1] 
        } // kurawal penutup for
    } // kurawal penutup metode insertionSort
    
    static String IndeksUrut(int[] data, int target, int hasil, int[] hitung) { // metode IndeksUrut dengan parameter array data, target, hasil, dan array hitung
        String semua = ""; // deklarasi string kosong untuk menampung semua indeks yang cocok
        if (hasil != -1) { // jika kondisi hasil tidak sama dengan -1
            int kiri = hasil - 1; // deklarasi kiri bertipe data int dengan inisialisasi hasil - 1
            while (kiri >= 0) { // perulangan akan dijalankan selama kiri lebih dari atau sama dengan 0
                hitung[0]++; // array hitung ke-0 akan bertambah
                if (data[kiri] == target) { // jika array data[kiri] sama dengan target
                    kiri--; // maka kiri akan berkurang 1
                } else { // kondisi sebelumnya tidak terpenuhi
                    break; // keluar dari perulangan while
                } // kurawal penutup else
            } // kurawal penutup while
            
            int kanan = hasil + 1; // deklarasi kanan bertipe data int dengan inisialisasi hasil + 1
            while (kanan < data.length) { // perulangan akan diujalankan selama kanan kurang dari panjang data
                hitung[0]++;  // array hitung ke-0 akan bertambah
                if (data[kanan] == target) { // jika array data[kanan] sama dengan target
                    kanan++; // maka kanan akan bertambah 1
                } else { // kondisi sebelumnya tidak terpenuhi
                    break; // keluar dari perulangan while
                } // kurawal penutup else
            } // kurawal penutup while
            for (int i = kiri + 1; i < kanan; i++) { /* perulangan for dengan i inisialisasi kiri + 1, i akan dilakukan hingga kurang dari kanan,
                                                     i akan bertambah 1 setiap perulangan */
                semua += i + " "; // menambahkan indeks i beserta spasi ke dalam variabel semua
            } // kurawal penutup perulangan for
        } // kurawal penutup if
        return semua; // mengembalikan string yang berisi semua indeks ke pemanggil
    } // kurawal penutup metode IndeksUrut
    
    static int linearSearch(int[] data, int target){ // metode linearSearch bertipe data int denga parameter data dan target
        int hitung=0; // deklarasi hitung berinisialisasi 0 
        int hasil=-1; // deklarasi hasil berinisialisasi -1
        String semua = "";
        for (int i = 0; i < data.length; i++) {  /* perulangan for dengan i bernilai awal 0, i akan dilakukan hingga kurang dari data.length,
                                                     i akan bertambah 1 setiap perulangan */
            hitung++; // hitung bertambah 1
            if (data[i] == target){ // jika kondisi data[i] sama dengan target
                if (hasil == -1) // jika kondisi hasil sama dengan -1
                    hasil = i; // menyimpan nilai i ke hasil 
                semua += i + " "; // menambahkan indeks i beserta spasi ke dalam variabel semua
                
            } // kurawal penutup if
        } // kurawal penutup for 
        tampilkanSemuaIndeks(hasil, semua);
        System.out.println("Perbandingan linear search :" + hitung); // menampilkan tulisan perbandingan linear search dan menapilkan hitung
        return hasil; // mengembalikkan hasil ke metode yang dipanggil
    } // kurawal penutup metode linearSearch
    
    static int binarySearch(int[] data, int target){ // metode binarySearch bertipe data int dengan parameter data dan target
        int[] hitung={0}; // deklarasi hitung berinisialisasi 0
        int hasil=-1; // deklarasi hasil berinisialisasi -1
        int left=0, right=data.length-1;  // deklarasi left dan right bertipe data int. inisialisasi left=0, right=data.length-1
        while (left <= right && hasil == -1) { // ulangi perulangan while jika left kurang dari atau sama dengan right dan hasil sama dengan -1
            int mid = left + (right - left) / 2; // deklarasi mid bertipe data int yang berinisialisasi left+(right-left)/2
            hitung[0]++; // hitung bertambah 1
            if (data[mid] == target) { // jika kondisi data[mid] sama dengan target
                hasil = mid; // nilai mid disimpan ke hasil, lalu perulangan berhenti karena hasil sudah bukan -1
            } else if (data[mid] < target) // jika kondisi data[mid] kurang dari target
                left = mid + 1; // maka mid+1 disimpan ke left
            else  // jika tidak 
                right = mid - 1;  // maka mid-1 disimpan ke right
    } // kurawal  penutup while
        String semua = IndeksUrut(data, target, hasil, hitung); // deklarasi variabel semua berisi metode indeksUrut berparameter data, target, hasil, dan hitung
        tampilkanSemuaIndeks(hasil, semua); // memanggil metode tampilkanSemuaIndeks dengan parameter hasil dan semua
        System.out.println("Perbandingan binary search :" + hitung[0]); // menampilkan jumlah perbandingan binary search yang tersimpan di hitung ke 0
        return hasil; // mengembalikkan hasil ke metode yang dipanggil
    } // kurawal penutup metode binarySearch
    
    static int interpolationSearch(int[] data, int target){ // metode interpolationSearch bertipe data int dengan parameter data dan target
        int[] hitung={0}; // deklarasi hitung berinisialisasi 0
        int hasil=-1; // deklarasi hasil berinisialisasi -1
        int low = 0, high = data.length - 1; // deklarasi low dan high bertipe data int. inisialisasi low=0, high=data.length-1
        while (low <= high && hasil == -1 && target >= data[low] && target <= data[high]) { /* ulangi perulangan while jika low kurang dari 
                                                                                               atau sama dengan high dan hasil sama dengan -1 dan 
                                                                                               target lebih besar dari sama dengan data[low]
                                                                                               dan target kurang dari atau sama dengan data[high]*/                                                                       
                                                                                               
            if (data[low] == data[high]) { // jika kondisi data[low] sama dengan data[high]
                hitung[0]++; // maka hitung bertambah 1
             if (data[low] == target) { // jika kondisi data[low] sama dengan target
                hasil = low; // maka hasil sama dengan low
             } // kurawal penutup if
             break; // keluaar dari perulangan while
            } // kurawal penutup if
        int pos = low + (int)(((long)(target-data[low]) * (high-low)) / (data[high]-data[low])); /* deklarasi pos bertipe data int, rumus interpolasi 
                                                                                                    untuk memperkirakan posisi target (long dipakai 
                                                                                                    agar hasil perkalian tidak melebihi batas int)*/
        hitung[0]++; // hitung bertambah 1
        if (data[pos] == target) { // jika kondisi data[pos] sama dengan target
            hasil = pos; // maka hasil sama dengan pos
        } else if (data[pos] < target){ // jika tidak, dan data[pos] kurang dari target
            low = pos + 1; // maka pos+1 lalu disimpan ke low
        } else { // jika kondisi tidak memenuhi
            high = pos - 1; // maka pos-1 disimpan ke high
        } // kurawal penutup else
        } // kurawal penutup while
        String semua = IndeksUrut(data, target, hasil, hitung); // deklarasi variabel semua berisi metode indeksUrut berparameter data, target, hasil, dan hitung
        tampilkanSemuaIndeks(hasil, semua); // memanggil metode tampilkanSemuaIndeks dengan parameter hasil dan semua
        System.out.println("Perbandingan interpolation search :" + hitung[0]); // menampilkan jumlah perbandingan interpolation search yang tersimpan di hitung ke 0
        return hasil; // mengembalikan hasil ke metode yang dipanggil 
        } // kurawal penutup metode interpolationSearch
    
    
    static void bandingSearching(String namaDataset, int[] data, int[] dataUrut, int target){ /* metode bandingSearching yang berparameter namaDataset, 
                                                                                 data, dan target*/
        System.out.println("Dataset "+namaDataset+ ", target "+target); // menampilkan tulisan Dataset dan target, beserta hasilnya
        linearSearch(data, target); // memanggil metode linearSearch dengan parameter data dan target
        binarySearch(data, target); // memanggil metode binarySearch dengan parameter data dan target
        interpolationSearch(data, target); // memanggil metode interpolationSearch dengan parameter data dan target
        System.out.println();  // menampilkan baris kosong yang berfungsi memberi jarak enter 
    } // kurawal penutup metode bandingSearching
}

