import java.util.Scanner;

public class Rekursif {

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    public static int hitungJumlahDeretFibonacci(int n) {
        if (n < 0) {
            return 0;
        }
        if (n == 0) {
            return fibonacci(0); 
        }
        return fibonacci(n) + hitungJumlahDeretFibonacci(n - 1);
    }


    public static long hitungPangkat(int basis, int eksponen) {
        if (eksponen == 0) {
            return 1; 
        } else if (eksponen == 1) {
            return basis; 
        } else if (eksponen < 0) {
             System.out.println("Warning: Fungsi ini idealnya untuk eksponen non-negatif.");
             return 0; 
        } else {
            return basis * hitungPangkat(basis, eksponen - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Penjumlahan Deret Fibonacci Rekursif");
        System.out.print("Masukkan jumlah deret fibonacci (n): ");
        int jumlahDeret = scanner.nextInt(); 
        
        System.out.print("Deret Fibonacci: ");
        int total = 0;
        for (int i = 0; i < jumlahDeret; i++) {
            int fib = fibonacci(i);
            System.out.print(fib);
            total += fib;
            if (i < jumlahDeret - 1) {
                System.out.print(" + ");
            }
        }

        System.out.println("\nOutput: " + total);
        System.out.println("2. Hitung Pangkat Bilangan Rekursif");
        System.out.print("Input Bilangan: ");
        int basis = scanner.nextInt();
        System.out.print("Input Pangkat: ");
        int eksponen = scanner.nextInt();
        
        long hasilPangkat = hitungPangkat(basis, eksponen);
        
        System.out.println("Hasil " + basis + " pangkat " + eksponen + " = " + hasilPangkat);
        
        scanner.close();
    }
}