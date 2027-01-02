import java.util.*;

class PrintAllSubArrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int s = sc.nextInt();
        int arr[] = new int[s];

        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                System.out.print("[");

                for (int k = i; k <= j; k++) {

                    System.out.print(arr[k]);

                    if (k < j) {
                        System.out.print(", ");
                    }
                }

                System.out.print("]");
                System.out.println();
            }
        }

        sc.close();
    }
}