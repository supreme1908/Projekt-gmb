
import java.util.Scanner;

public class Main {

    int[] tablica = new int[10];

    void wczytaj() {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.print("Podaj liczbe: ");
            tablica[i] = sc.nextInt();
        }
    }

    void sortuj() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9 - i; j++) {

                if (tablica[j] < tablica[j + 1]) {
                    int temp = tablica[j];
                    tablica[j] = tablica[j + 1];
                    tablica[j + 1] = temp;
                }

            }
        }
    }

    void wyswietl() {
        for (int i = 0; i < 10; i++) {
            System.out.print(tablica[i] + " ");
        }
    }

    public static void main(String[] args) {
        Main program = new Main();

        program.wczytaj();
        program.sortuj();

        System.out.println("Tablica posortowana malejaco:");
        program.wyswietl();
    }
}
