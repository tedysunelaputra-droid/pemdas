

    import java.util.Scanner;

        public class Livecodepemdas {
            public static void main(String[] args) {
                Scanner in = new Scanner(System.in);
                String ulang;

                do {
                    System.out.println("\n=== Program Menghitung Luas Bangun Datar ===");
                    System.out.println("Pilih jenis luas yang ingin dihitung:");
                    System.out.println("1. Luas Persegi (sisi)");
                    System.out.println("2. Luas Persegi Panjang (panjang, lebar)");
                    System.out.println("3. Luas Segitiga (alas, tinggi)");
                    System.out.println("4. Luas Lingkaran (jari-jari)");
                    System.out.print("Masukkan pilihan (1-4): ");
                    int pilihan = in.nextInt();

                    switch (pilihan) {
                        case 1:
                            luasPersegi();
                            break;
                        case 2:
                            luasPersegiPanjang();
                            break;
                        case 3:
                            luasSegitiga();
                            break;
                        case 4:
                            luasLingkaran();
                            break;
                        default:
                            System.out.println("Pilihan tidak valid.");
                    }

                    System.out.print("\nApakah Anda ingin menghitung lagi? (y/n): ");
                    ulang = in.next();
                } while (ulang.equalsIgnoreCase("y"));

                System.out.println("Terima kasih telah menggunakan program.");
            }


            private static void luasPersegi() {
                Scanner in = new Scanner(System.in);
                System.out.print("Masukkan panjang sisi: ");
                double sisi = in.nextDouble();
                double luas = sisi * sisi;
                System.out.printf("Luas Persegi: %.2f\n", luas);
            }

            private static void luasPersegiPanjang() {
                Scanner in = new Scanner(System.in);
                System.out.print("Masukkan panjang: ");
                double panjang = in.nextDouble();
                System.out.print("Masukkan lebar: ");
                double lebar = in.nextDouble();
                double luas = panjang * lebar;
                System.out.printf("Luas Persegi Panjang: %.2f\n", luas);
            }

            private static void luasSegitiga() {
                Scanner in = new Scanner(System.in);
                System.out.print("Masukkan alas: ");
                double alas = in.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double tinggi = in.nextDouble();
                double luas = 0.5 * alas * tinggi;
                System.out.printf("Luas Segitiga: %.2f\n", luas);
            }

            private static void luasLingkaran() {
                Scanner in = new Scanner(System.in);
                System.out.print("Masukkan jari-jari: ");
                double r = in.nextDouble();
                double luas = Math.PI * r * r;
                System.out.printf("Luas Lingkaran: %.2f\n", luas);
            }
        }
