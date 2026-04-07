import java.util.*;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    public String toString() {
        return name + ":" + riskScore + " (Bal:" + accountBalance + ")";
    }
}

public class prblm2 {

    // ---------------- BUBBLE SORT (ASCENDING RISK) ----------------
    public static void bubbleSort(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {

                    // swap
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                    swapped = true;
                }
            }

            if (!swapped) break; // optimization
        }

        System.out.println("\nBubble Sort (Ascending Risk):");
        printArray(arr);
        System.out.println("Total Swaps: " + swaps);
    }

    // ---------------- INSERTION SORT (DESC RISK + BALANCE) ----------------
    public static void insertionSort(Client[] arr) {

        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            // Sort by risk DESC, if equal → higher balance first
            while (j >= 0 && compare(arr[j], key) < 0) {
                arr[j + 1] = arr[j]; // shift
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("\nInsertion Sort (Descending Risk + Balance):");
        printArray(arr);
    }

    // Comparator for DESC risk + balance
    public static int compare(Client c1, Client c2) {
        if (c1.riskScore != c2.riskScore) {
            return Integer.compare(c1.riskScore, c2.riskScore);
        }
        return Double.compare(c1.accountBalance, c2.accountBalance);
    }

    // ---------------- TOP N HIGH-RISK CLIENTS ----------------
    public static void printTopN(Client[] arr, int n) {
        System.out.println("\nTop " + n + " Highest Risk Clients:");

        for (int i = 0; i < Math.min(n, arr.length); i++) {
            System.out.println(arr[i]);
        }
    }

    // ---------------- UTILITY ----------------
    public static void printArray(Client[] arr) {
        for (Client c : arr) {
            System.out.print(c.name + ":" + c.riskScore + "  ");
        }
        System.out.println();
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 2000),
                new Client("clientB", 50, 3000)
        };

        // Copy arrays
        Client[] bubbleArr = Arrays.copyOf(clients, clients.length);
        Client[] insertionArr = Arrays.copyOf(clients, clients.length);

        // Bubble Sort
        bubbleSort(bubbleArr);

        // Insertion Sort
        insertionSort(insertionArr);

        // Top 3 (or Top 10 for real case)
        printTopN(insertionArr, 3);
    }
}